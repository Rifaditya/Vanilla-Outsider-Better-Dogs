// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
// Verified against: Minecraft 1.21.11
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

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Contract test verifying that YACL flee-chance tooltip descriptions in en_us and id_id
 * explicitly document the < 30% HP trigger and contain no stale "when threatened" phrasing.
 */
@DisplayName("Pillar 1/4: Flee Chance Localization Contract Tests")
public class FleeChanceLocalizationContractTest {

    private static final List<String> TARGET_KEYS = List.of(
        "config.betterdogs.aggressiveFleeChance.description",
        "config.betterdogs.pacifistFleeChance.description",
        "config.betterdogs.normalFleeChance.description"
    );

    @Test
    @DisplayName("en_us.json and id_id.json are valid UTF-8 without BOM and specify 30% HP flee trigger")
    public void testFleeChanceDescriptionsSpecifyLowHealthThreshold() throws IOException {
        JsonObject enUs = loadLangJson("/assets/betterdogs/lang/en_us.json");
        JsonObject idId = loadLangJson("/assets/betterdogs/lang/id_id.json");

        for (String key : TARGET_KEYS) {
            assertTrue(enUs.has(key), "Missing key in en_us.json: " + key);
            String enVal = enUs.get(key).getAsString();
            assertTrue(enVal.contains("under 30% HP"),
                "en_us key " + key + " must specify 'under 30% HP', got: " + enVal);

            assertTrue(idId.has(key), "Missing key in id_id.json: " + key);
            String idVal = idId.get(key).getAsString();
            assertTrue(idVal.contains("di bawah 30% HP"),
                "id_id key " + key + " must specify 'di bawah 30% HP', got: " + idVal);
        }

        assertNoStaleThreatenedPhrasing(enUs, "en_us.json");
        assertNoStaleThreatenedPhrasing(idId, "id_id.json");
    }

    private static JsonObject loadLangJson(String resourcePath) throws IOException {
        try (InputStream is = FleeChanceLocalizationContractTest.class.getResourceAsStream(resourcePath)) {
            assertNotNull(is, "Missing localization resource: " + resourcePath);
            byte[] bytes = is.readAllBytes();
            boolean hasBom = bytes.length >= 3
                && (bytes[0] & 0xFF) == 0xEF
                && (bytes[1] & 0xFF) == 0xBB
                && (bytes[2] & 0xFF) == 0xBF;
            assertFalse(hasBom, "Localization file must be UTF-8 without BOM: " + resourcePath);

            String content = new String(bytes, StandardCharsets.UTF_8);
            JsonElement parsed = JsonParser.parseString(content);
            assertTrue(parsed.isJsonObject(), "Localization root must be a JsonObject: " + resourcePath);
            return parsed.getAsJsonObject();
        }
    }

    private static void assertNoStaleThreatenedPhrasing(JsonObject json, String fileName) {
        for (Map.Entry<String, JsonElement> entry : json.entrySet()) {
            String valueLower = entry.getValue().getAsString().toLowerCase(Locale.ROOT);
            assertFalse(valueLower.contains("when threatened"),
                fileName + " contains stale 'when threatened' in key " + entry.getKey());
            assertFalse(valueLower.contains("saat terancam"),
                fileName + " contains stale 'saat terancam' in key " + entry.getKey());
        }
    }
}
