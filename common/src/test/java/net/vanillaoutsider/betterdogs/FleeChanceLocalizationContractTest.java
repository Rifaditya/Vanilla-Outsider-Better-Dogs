// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
// Verified against: Minecraft 1.21.1
package net.vanillaoutsider.betterdogs;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("BL-BD-065: Flee Chance YACL Localization Contract Tests")
public class FleeChanceLocalizationContractTest {

    private static final String EN_US_PATH = "/assets/betterdogs/lang/en_us.json";
    private static final String ID_ID_PATH = "/assets/betterdogs/lang/id_id.json";

    private static final List<String> FLEE_DESCRIPTION_KEYS = List.of(
        "config.betterdogs.aggressiveFleeChance.description",
        "config.betterdogs.pacifistFleeChance.description",
        "config.betterdogs.normalFleeChance.description"
    );

    @Test
    @DisplayName("Assert en_us.json and id_id.json are valid UTF-8 without BOM and contain low-health (< 30% HP) wording")
    void testFleeChanceDescriptionsClarifyLowHealthTrigger() throws IOException {
        JsonObject enUs = loadUtf8JsonWithoutBom(EN_US_PATH);
        JsonObject idId = loadUtf8JsonWithoutBom(ID_ID_PATH);

        for (String key : FLEE_DESCRIPTION_KEYS) {
            assertTrue(enUs.has(key), "Missing key in en_us.json: " + key);
            String enVal = enUs.get(key).getAsString();
            assertTrue(enVal.contains("under 30% HP"), "en_us key " + key + " must mention 'under 30% HP', got: " + enVal);

            assertTrue(idId.has(key), "Missing key in id_id.json: " + key);
            String idVal = idId.get(key).getAsString();
            assertTrue(idVal.contains("di bawah 30% HP"), "id_id key " + key + " must mention 'di bawah 30% HP', got: " + idVal);
        }

        assertNoForbiddenPhrase(enUs, EN_US_PATH);
        assertNoForbiddenPhrase(idId, ID_ID_PATH);
    }

    private static JsonObject loadUtf8JsonWithoutBom(String resourcePath) throws IOException {
        try (InputStream stream = FleeChanceLocalizationContractTest.class.getResourceAsStream(resourcePath)) {
            assertNotNull(stream, "Localization resource not found on classpath: " + resourcePath);
            byte[] raw = stream.readAllBytes();
            boolean hasBom = raw.length >= 3
                && (raw[0] & 0xFF) == 0xEF
                && (raw[1] & 0xFF) == 0xBB
                && (raw[2] & 0xFF) == 0xBF;
            assertFalse(hasBom, "Localization file must be UTF-8 without BOM: " + resourcePath);

            String text = new String(raw, StandardCharsets.UTF_8);
            JsonElement parsed = JsonParser.parseString(text);
            assertTrue(parsed.isJsonObject(), "Localization JSON root must be a JsonObject: " + resourcePath);
            return parsed.getAsJsonObject();
        }
    }

    private static void assertNoForbiddenPhrase(JsonObject langObj, String resourcePath) {
        for (Map.Entry<String, JsonElement> entry : langObj.entrySet()) {
            JsonElement value = entry.getValue();
            if (!value.isJsonPrimitive()) {
                continue;
            }
            String lower = value.getAsString().toLowerCase(Locale.ROOT);
            assertFalse(lower.contains("when threatened"),
                "Found forbidden 'when threatened' phrase in " + resourcePath + " at key " + entry.getKey());
            assertFalse(lower.contains("saat terancam"),
                "Found forbidden 'saat terancam' phrase in " + resourcePath + " at key " + entry.getKey());
        }
    }
}
