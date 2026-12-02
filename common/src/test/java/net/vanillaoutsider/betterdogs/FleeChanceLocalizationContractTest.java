// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
// Verified against: Minecraft 26.1.2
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

@DisplayName("Pillar 1/5: Flee Chance Localization Contract Tests")
public class FleeChanceLocalizationContractTest {

    private static final String EN_US_PATH = "/assets/vanilla-outsider-better-dogs/lang/en_us.json";
    private static final String ID_ID_PATH = "/assets/vanilla-outsider-better-dogs/lang/id_id.json";

    private static final List<String> FLEE_CHANCE_DESCRIPTION_KEYS = List.of(
            "config.betterdogs.aggressiveFleeChance.description",
            "config.betterdogs.pacifistFleeChance.description",
            "config.betterdogs.normalFleeChance.description"
    );

    @Test
    @DisplayName("en_us.json and id_id.json parse cleanly without UTF-8 BOM and clarify under 30% HP")
    public void testFleeChanceDescriptionsClarifyLowHealthTrigger() throws IOException {
        JsonObject enUs = loadJsonWithoutBom(EN_US_PATH);
        JsonObject idId = loadJsonWithoutBom(ID_ID_PATH);

        for (String key : FLEE_CHANCE_DESCRIPTION_KEYS) {
            assertTrue(enUs.has(key), "Missing key in en_us.json: " + key);
            assertTrue(idId.has(key), "Missing key in id_id.json: " + key);

            String enValue = enUs.get(key).getAsString();
            String idValue = idId.get(key).getAsString();

            assertTrue(enValue.contains("under 30% HP"),
                    "en_us.json key '" + key + "' must explicitly mention 'under 30% HP', got: " + enValue);
            assertTrue(idValue.contains("di bawah 30% HP"),
                    "id_id.json key '" + key + "' must explicitly mention 'di bawah 30% HP', got: " + idValue);
        }

        assertNoLegacyThreatenedPhrasing(EN_US_PATH, enUs);
        assertNoLegacyThreatenedPhrasing(ID_ID_PATH, idId);
    }

    private static JsonObject loadJsonWithoutBom(String resourcePath) throws IOException {
        byte[] bytes;
        try (InputStream is = FleeChanceLocalizationContractTest.class.getResourceAsStream(resourcePath)) {
            assertNotNull(is, "Missing localization resource on classpath: " + resourcePath);
            bytes = is.readAllBytes();
        }

        boolean hasBom = bytes.length >= 3
                && (bytes[0] & 0xFF) == 0xEF
                && (bytes[1] & 0xFF) == 0xBB
                && (bytes[2] & 0xFF) == 0xBF;
        assertFalse(hasBom, "Localization file must be UTF-8 without BOM: " + resourcePath);

        String json = new String(bytes, StandardCharsets.UTF_8);
        JsonElement parsed = JsonParser.parseString(json);
        assertTrue(parsed != null && parsed.isJsonObject(), "Expected root JsonObject in " + resourcePath);
        return parsed.getAsJsonObject();
    }

    private static void assertNoLegacyThreatenedPhrasing(String resourcePath, JsonObject jsonObject) {
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String value = entry.getValue().getAsString().toLowerCase(Locale.ROOT);
            assertFalse(value.contains("when threatened"),
                    resourcePath + " key '" + entry.getKey() + "' must not contain 'when threatened': " + entry.getValue());
            assertFalse(value.contains("saat terancam"),
                    resourcePath + " key '" + entry.getKey() + "' must not contain 'saat terancam': " + entry.getValue());
        }
    }
}
