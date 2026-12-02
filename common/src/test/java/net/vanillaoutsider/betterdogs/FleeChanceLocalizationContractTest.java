// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
// Verified against: Minecraft 1.20.1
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

@DisplayName("BL-BD-065: Dual-Namespace Flee Chance Localization Contract Tests")
public class FleeChanceLocalizationContractTest {

    private static final List<String> FLEE_DESCRIPTION_KEYS = List.of(
            "config.betterdogs.aggressiveFleeChance.description",
            "config.betterdogs.pacifistFleeChance.description",
            "config.betterdogs.normalFleeChance.description"
    );

    private static final List<String> EN_PATHS = List.of(
            "/assets/betterdogs/lang/en_us.json",
            "/assets/vanilla-outsider-better-dogs/lang/en_us.json"
    );

    private static final List<String> ID_PATHS = List.of(
            "/assets/betterdogs/lang/id_id.json",
            "/assets/vanilla-outsider-better-dogs/lang/id_id.json"
    );

    @Test
    @DisplayName("Assert all 4 dual-namespace lang JSONs parse as UTF-8 without BOM and clarify 30% HP trigger")
    void testDualNamespaceFleeChanceDescriptions() throws IOException {
        for (String path : EN_PATHS) {
            JsonObject lang = loadLangJson(path);
            for (String key : FLEE_DESCRIPTION_KEYS) {
                assertTrue(lang.has(key), "Missing key " + key + " in " + path);
                String value = lang.get(key).getAsString();
                assertTrue(value.contains("under 30% HP"),
                        "Expected 'under 30% HP' in " + path + " [" + key + "], got: " + value);
            }
            assertNoBannedThreatenedPhrases(path, lang);
        }

        for (String path : ID_PATHS) {
            JsonObject lang = loadLangJson(path);
            for (String key : FLEE_DESCRIPTION_KEYS) {
                assertTrue(lang.has(key), "Missing key " + key + " in " + path);
                String value = lang.get(key).getAsString();
                assertTrue(value.contains("di bawah 30% HP"),
                        "Expected 'di bawah 30% HP' in " + path + " [" + key + "], got: " + value);
            }
            assertNoBannedThreatenedPhrases(path, lang);
        }
    }

    private static JsonObject loadLangJson(String resourcePath) throws IOException {
        try (InputStream stream = FleeChanceLocalizationContractTest.class.getResourceAsStream(resourcePath)) {
            assertNotNull(stream, "Missing classpath localization file: " + resourcePath);
            byte[] rawBytes = stream.readAllBytes();
            boolean hasUtf8Bom = rawBytes.length >= 3
                    && (rawBytes[0] & 0xFF) == 0xEF
                    && (rawBytes[1] & 0xFF) == 0xBB
                    && (rawBytes[2] & 0xFF) == 0xBF;
            assertFalse(hasUtf8Bom, "UTF-8 BOM is forbidden in " + resourcePath);

            String content = new String(rawBytes, StandardCharsets.UTF_8);
            JsonElement parsed = JsonParser.parseString(content);
            assertTrue(parsed.isJsonObject(), "Expected root JsonObject in " + resourcePath);
            return parsed.getAsJsonObject();
        }
    }

    private static void assertNoBannedThreatenedPhrases(String resourcePath, JsonObject lang) {
        for (Map.Entry<String, JsonElement> entry : lang.entrySet()) {
            if (!entry.getValue().isJsonPrimitive()) {
                continue;
            }
            String lower = entry.getValue().getAsString().toLowerCase(Locale.ROOT);
            assertFalse(lower.contains("when threatened"),
                    "Found banned phrase 'when threatened' in " + resourcePath + " [" + entry.getKey() + "]");
            assertFalse(lower.contains("saat terancam"),
                    "Found banned phrase 'saat terancam' in " + resourcePath + " [" + entry.getKey() + "]");
        }
    }
}
