// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.vanillaoutsider.betterdogs.command;

import net.minecraft.SharedConstants;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.contents.PlainTextContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("BL-BD-066: Better Dogs Command Interactivity & Component AST Tests")
class BetterDogsCommandInteractivityTest {

    private static final String EXPECTED_LICENSE = "// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3";
    private static final String HELP_HEADER = "--- Vanilla Outsider: Better Dogs Commands ---";

    @BeforeAll
    static void initMinecraft() {
        try {
            SharedConstants.tryDetectVersion();
            Bootstrap.bootStrap();
        } catch (Throwable ignored) {
        }
    }

    private static Path findProjectRoot() {
        Path dir = Paths.get(System.getProperty("user.dir")).toAbsolutePath();
        Path parent = dir;
        while (parent != null) {
            if (Files.exists(parent.resolve("src/main/java/net/vanillaoutsider/betterdogs/command/BetterDogsCommand.java"))
                    || Files.exists(parent.resolve("common/src/main/java/net/vanillaoutsider/betterdogs/command/BetterDogsCommand.java"))) {
                return parent;
            }
            parent = parent.getParent();
        }
        return dir;
    }

    private static List<Component> collectNodes(Component root) {
        List<Component> nodes = new ArrayList<>();
        collectNodesRecursive(root, nodes);
        return nodes;
    }

    private static void collectNodesRecursive(Component node, List<Component> out) {
        out.add(node);
        for (Component sibling : node.getSiblings()) {
            collectNodesRecursive(sibling, out);
        }
    }

    private static void assertAllTranslatableHaveFallback(Component root) {
        if (root.getContents() instanceof TranslatableContents translatable) {
            String fallback = translatable.getFallback();
            assertNotNull(fallback, "TranslatableContents must define non-null fallback for key: " + translatable.getKey());
            assertFalse(fallback.isBlank(), "TranslatableContents must define non-blank fallback for key: " + translatable.getKey());
        }
        HoverEvent hover = root.getStyle().getHoverEvent();
        if (hover != null && hover.getAction() == HoverEvent.Action.SHOW_TEXT) {
            Component hoverText = hover.getValue(HoverEvent.Action.SHOW_TEXT);
            if (hoverText != null) {
                assertAllTranslatableHaveFallback(hoverText);
            }
        }
        for (Component sibling : root.getSiblings()) {
            assertAllTranslatableHaveFallback(sibling);
        }
    }

    private static String extractPlainLiteralText(Component node) {
        if (node.getContents() instanceof PlainTextContents plain) {
            return plain.text();
        }
        return null;
    }

    @Test
    @DisplayName("Pillar 1: Fuzzing & Null Safety across normalizeLiteral, buildRootHint, and buildHelpMessage")
    void testFuzzingAndNullSafety() {
        String[] inputs = {null, "", "   ", "/bd", "//betterdogs", "betterdogs", "bd"};
        for (String input : inputs) {
            String normalized = assertDoesNotThrow(() -> BetterDogsCommandHelpBuilder.normalizeLiteral(input));
            assertNotNull(normalized);
            assertFalse(normalized.isBlank(), "Normalized literal must never be blank for input: " + input);
            assertFalse(normalized.startsWith("/"), "Normalized literal must strip leading '/': " + normalized);

            Component hint = assertDoesNotThrow(() -> BetterDogsCommandHelpBuilder.buildRootHint(input));
            assertNotNull(hint);
            String hintText = hint.getString();
            assertTrue(hintText.contains("/" + normalized + " help"), "Hint must contain normalized command: " + hintText);
            assertFalse(hintText.contains("//"), "Hint must never contain '//': " + hintText);

            Component help = assertDoesNotThrow(() -> BetterDogsCommandHelpBuilder.buildHelpMessage(input));
            assertNotNull(help);
            String helpText = help.getString();
            assertTrue(helpText.contains("/" + normalized + " status"), "Help must contain normalized status command");
            assertTrue(helpText.contains(BetterDogsCommandHelpBuilder.LEGACY_PERMISSION_LABEL), "Help must include legacy permission label");
            assertFalse(helpText.contains("//"), "Help must never contain '//': " + helpText);

            Component helpNullPerm = assertDoesNotThrow(() -> BetterDogsCommandHelpBuilder.buildHelpMessage(input, null));
            assertFalse(helpNullPerm.getString().contains("(null)"), "Null permissionLabel must never render '(null)'");

            Component helpEmptyPerm = assertDoesNotThrow(() -> BetterDogsCommandHelpBuilder.buildHelpMessage(input, ""));
            assertFalse(helpEmptyPerm.getString().contains("(null)"), "Empty permissionLabel must never render '(null)'");
            assertFalse(helpEmptyPerm.getString().endsWith(" "), "Empty permissionLabel must not leave trailing space");
        }

        assertEquals("betterdogs", BetterDogsCommandHelpBuilder.normalizeLiteral(null));
        assertEquals("betterdogs", BetterDogsCommandHelpBuilder.normalizeLiteral(""));
        assertEquals("betterdogs", BetterDogsCommandHelpBuilder.normalizeLiteral("   "));
        assertEquals("bd", BetterDogsCommandHelpBuilder.normalizeLiteral("/bd"));
        assertEquals("betterdogs", BetterDogsCommandHelpBuilder.normalizeLiteral("//betterdogs"));
        assertEquals("betterdogs", BetterDogsCommandHelpBuilder.normalizeLiteral("betterdogs"));
        assertEquals("bd", BetterDogsCommandHelpBuilder.normalizeLiteral("bd"));
    }

    @Test
    @DisplayName("Pillar 2: 50-Thread Concurrency safety and deterministic output")
    void testConcurrency50Threads() throws InterruptedException {
        String expectedHint = BetterDogsCommandHelpBuilder.buildRootHint("betterdogs").getString();
        String expectedHelp = BetterDogsCommandHelpBuilder.buildHelpMessage("bd").getString();
        String expectedFooter = BetterDogsSupportFooter.build().getString();

        int threadCount = 50;
        int iterationsPerThread = 50;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch startGate = new CountDownLatch(1);
        CountDownLatch doneGate = new CountDownLatch(threadCount);
        AtomicReference<Throwable> firstFailure = new AtomicReference<>();

        try {
            for (int t = 0; t < threadCount; t++) {
                executor.submit(() -> {
                    try {
                        startGate.await();
                        for (int i = 0; i < iterationsPerThread; i++) {
                            String hint = BetterDogsCommandHelpBuilder.buildRootHint("betterdogs").getString();
                            String help = BetterDogsCommandHelpBuilder.buildHelpMessage("bd").getString();
                            String footer = BetterDogsSupportFooter.build().getString();
                            if (!expectedHint.equals(hint) || !expectedHelp.equals(help) || !expectedFooter.equals(footer)) {
                                throw new AssertionError("Concurrent component output mismatch");
                            }
                        }
                    } catch (Throwable ex) {
                        firstFailure.compareAndSet(null, ex);
                    } finally {
                        doneGate.countDown();
                    }
                });
            }

            startGate.countDown();
            assertTrue(doneGate.await(30, TimeUnit.SECONDS), "50-thread concurrency batch timed out");
            assertNull(firstFailure.get(), () -> "Concurrent invocation failed: " + firstFailure.get());
        } finally {
            executor.shutdownNow();
            executor.awaitTermination(5, TimeUnit.SECONDS);
        }
    }

    @Test
    @DisplayName("Pillar 3: Sidedness, License Header & Zero DasikSupportHelper Source Audit")
    void testSidednessAndLicenseAudit() throws IOException {
        Path root = findProjectRoot();
        Path cmdDir = Files.exists(root.resolve("common/src/main/java/net/vanillaoutsider/betterdogs/command"))
                ? root.resolve("common/src/main/java/net/vanillaoutsider/betterdogs/command")
                : root.resolve("src/main/java/net/vanillaoutsider/betterdogs/command");

        List<String> filesToAudit = List.of(
                "BetterDogsCommandHelpBuilder.java",
                "BetterDogsSupportFooter.java",
                "BetterDogsCommand.java"
        );

        for (String fileName : filesToAudit) {
            Path filePath = cmdDir.resolve(fileName);
            assertTrue(Files.exists(filePath), "Expected source file to exist: " + filePath);
            List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
            assertFalse(lines.isEmpty(), "Source file must not be empty: " + fileName);
            String line1 = lines.get(0).trim();
            if (line1.startsWith("\uFEFF")) {
                line1 = line1.substring(1);
            }
            assertEquals(EXPECTED_LICENSE, line1, "Line 1 GPLv3 header mismatch in " + fileName);

            String content = String.join("\n", lines);
            assertFalse(content.contains("net.minecraft.client."), "Server command class must not import net.minecraft.client.*: " + fileName);
            assertFalse(content.contains("DasikSupportHelper"), "Command classes must not reference DasikSupportHelper: " + fileName);
        }
    }

    @Test
    @DisplayName("Pillar 4: Recursive Component AST Assertions for Root Hint (betterdogs & bd)")
    void testRootHintAst() {
        for (String lit : List.of("betterdogs", "bd")) {
            Component hint = BetterDogsCommandHelpBuilder.buildRootHint(lit);
            List<Component> nodes = collectNodes(hint);

            List<String> suggestPayloads = new ArrayList<>();
            List<String> hoverPayloads = new ArrayList<>();
            int runCommandCount = 0;

            for (Component node : nodes) {
                Style style = node.getStyle();
                ClickEvent click = style.getClickEvent();
                HoverEvent hover = style.getHoverEvent();

                if (click != null) {
                    if (click.getAction() == ClickEvent.Action.SUGGEST_COMMAND) {
                        suggestPayloads.add(click.getValue());
                    } else if (click.getAction() == ClickEvent.Action.RUN_COMMAND) {
                        runCommandCount++;
                    }
                }

                if (hover != null && hover.getAction() == HoverEvent.Action.SHOW_TEXT) {
                    Component showText = hover.getValue(HoverEvent.Action.SHOW_TEXT);
                    assertNotNull(showText);
                    hoverPayloads.add(showText.getString());
                }

                String literal = extractPlainLiteralText(node);
                if ("[Better Dogs]".equals(literal) || " Type ".equals(literal) || " for command reference.".equals(literal)) {
                    assertNull(click, "Static hint leaf '" + literal + "' must not carry ClickEvent");
                    assertNull(hover, "Static hint leaf '" + literal + "' must not carry HoverEvent");
                }
            }

            assertEquals(List.of("/" + lit + " help"), suggestPayloads);
            assertEquals(0, runCommandCount, "Root hint must never emit ClickEvent.Action.RUN_COMMAND");
            assertEquals(List.of("Click to suggest /" + lit + " help"), hoverPayloads);
        }
    }

    @Test
    @DisplayName("Pillar 4: Recursive Component AST Assertions for Help Message (betterdogs & bd)")
    void testHelpMessageAst() {
        for (String lit : List.of("betterdogs", "bd")) {
            Component help = BetterDogsCommandHelpBuilder.buildHelpMessage(lit);
            List<Component> nodes = collectNodes(help);

            List<String> suggestPayloads = new ArrayList<>();
            List<String> hoverPayloads = new ArrayList<>();
            int runCommandCount = 0;
            int descriptionLeafCount = 0;
            boolean sawGoldHeader = false;

            for (Component node : nodes) {
                Style style = node.getStyle();
                ClickEvent click = style.getClickEvent();
                HoverEvent hover = style.getHoverEvent();

                if (click != null) {
                    if (click.getAction() == ClickEvent.Action.SUGGEST_COMMAND) {
                        suggestPayloads.add(click.getValue());
                    } else if (click.getAction() == ClickEvent.Action.RUN_COMMAND) {
                        runCommandCount++;
                    }
                }

                if (hover != null && hover.getAction() == HoverEvent.Action.SHOW_TEXT) {
                    Component showText = hover.getValue(HoverEvent.Action.SHOW_TEXT);
                    assertNotNull(showText);
                    String tooltip = showText.getString();
                    assertEquals(tooltip.trim(), tooltip, "Hover tooltip must be trimmed with no trailing spaces: '" + tooltip + "'");
                    hoverPayloads.add(tooltip);
                }

                String literal = extractPlainLiteralText(node);
                if (HELP_HEADER.equals(literal)) {
                    sawGoldHeader = true;
                    assertNull(click, "GOLD help header must not carry ClickEvent");
                    assertNull(hover, "GOLD help header must not carry HoverEvent");
                } else if (literal != null && literal.startsWith(" - ")) {
                    descriptionLeafCount++;
                    assertNull(click, "Description leaf '" + literal + "' must not carry ClickEvent");
                    assertNull(hover, "Description leaf '" + literal + "' must not carry HoverEvent");
                }
            }

            assertTrue(sawGoldHeader, "Help message must contain GOLD header");
            assertEquals(6, descriptionLeafCount, "Help message must contain 6 plain description leaves");
            assertEquals(0, runCommandCount, "Help message must never emit ClickEvent.Action.RUN_COMMAND");

            List<String> expectedPayloads = List.of(
                    "/" + lit + " status",
                    "/" + lit + " inspect ",
                    "/" + lit + " get ",
                    "/" + lit + " set ",
                    "/" + lit + " reset",
                    "/" + lit + " reload"
            );
            assertEquals(expectedPayloads, suggestPayloads);

            List<String> expectedHovers = expectedPayloads.stream()
                    .map(p -> "Click to suggest " + p.trim())
                    .toList();
            assertEquals(expectedHovers, hoverPayloads);
        }
    }

    @Test
    @DisplayName("Pillar 4: Recursive Component AST Assertions for Support Footer")
    void testSupportFooterAst() {
        Component footer = BetterDogsSupportFooter.build();
        List<Component> nodes = collectNodes(footer);

        List<String> openUrls = new ArrayList<>();
        int hoverCount = 0;

        for (Component node : nodes) {
            ClickEvent click = node.getStyle().getClickEvent();
            if (click != null && click.getAction() == ClickEvent.Action.OPEN_URL) {
                openUrls.add(click.getValue());
            }
            HoverEvent hover = node.getStyle().getHoverEvent();
            if (hover != null && hover.getAction() == HoverEvent.Action.SHOW_TEXT) {
                hoverCount++;
            }
        }

        assertEquals(List.of(BetterDogsSupportFooter.DISCORD_URL, BetterDogsSupportFooter.KOFI_URL), openUrls);
        assertEquals(2, hoverCount, "Support footer must carry exactly 2 HoverEvent.Action.SHOW_TEXT entries");
        assertAllTranslatableHaveFallback(footer);
    }
}
