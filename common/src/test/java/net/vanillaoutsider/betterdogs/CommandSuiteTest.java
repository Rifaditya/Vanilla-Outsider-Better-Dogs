// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
// Verified against: Minecraft 26.1.2
package net.vanillaoutsider.betterdogs;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.CommandNode;
import net.dasik.social.api.command.GameRuleCommandBridge;
import net.minecraft.SharedConstants;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.level.gamerules.GameRule;
import net.vanillaoutsider.betterdogs.command.BetterDogsCommand;
import net.vanillaoutsider.betterdogs.command.CommandSuggestionsHelper;
import net.vanillaoutsider.betterdogs.registry.BetterDogsGameRules;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Step 34: In-Game Brigadier Command Suite Tests")
class CommandSuiteTest {

    private CommandDispatcher<CommandSourceStack> dispatcher;

    @BeforeAll
    static void initMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @BeforeEach
    void setUp() {
        dispatcher = new CommandDispatcher<>();
        BetterDogsCommand.register(dispatcher);
    }

    @Test
    @DisplayName("Assert root and alias command nodes and subnodes are registered")
    void testCommandNodesRegistered() {
        CommandNode<CommandSourceStack> root = dispatcher.getRoot().getChild("betterdogs");
        assertNotNull(root, "Root /betterdogs command should be registered in dispatcher");

        CommandNode<CommandSourceStack> alias = dispatcher.getRoot().getChild("bd");
        assertNotNull(alias, "Short alias /bd should be registered in dispatcher");

        // Verify subnodes under /betterdogs
        assertNotNull(root.getChild("help"), "Subcommand /betterdogs help should be present");
        assertNotNull(root.getChild("status"), "Subcommand /betterdogs status should be present");
        assertNotNull(root.getChild("inspect"), "Subcommand /betterdogs inspect should be present");
        assertNotNull(root.getChild("get"), "Subcommand /betterdogs get should be present");
        assertNotNull(root.getChild("set"), "Subcommand /betterdogs set should be present");
        assertNotNull(root.getChild("reset"), "Subcommand /betterdogs reset should be present");
        assertNotNull(root.getChild("reload"), "Subcommand /betterdogs reload should be present");
        assertNotNull(root.getChild("debug"), "Subcommand /betterdogs debug should be present");

        // Verify subnodes under /bd
        assertNotNull(alias.getChild("help"), "Subcommand /bd help should be present");
        assertNotNull(alias.getChild("status"), "Subcommand /bd status should be present");
        assertNotNull(alias.getChild("inspect"), "Subcommand /bd inspect should be present");
        assertNotNull(alias.getChild("get"), "Subcommand /bd get should be present");
        assertNotNull(alias.getChild("set"), "Subcommand /bd set should be present");
        assertNotNull(alias.getChild("reset"), "Subcommand /bd reset should be present");
        assertNotNull(alias.getChild("reload"), "Subcommand /bd reload should be present");
        assertNotNull(alias.getChild("debug"), "Subcommand /bd debug should be present");
    }

    @Test
    @DisplayName("Assert GameRule normalization and classification in CommandSuggestionsHelper")
    void testRuleNormalizationAndClassification() {
        assertEquals("bd_cliff_safety", CommandSuggestionsHelper.normalizeRuleName("cliff_safety"));
        assertEquals("bd_cliff_safety", CommandSuggestionsHelper.normalizeRuleName("bd_cliff_safety"));
        assertEquals("bd_friendly_fire_protection", CommandSuggestionsHelper.normalizeRuleName("friendly_fire_protection"));
        assertEquals("bd_horn_command_range", CommandSuggestionsHelper.normalizeRuleName("horn_command_range"));

        assertTrue(CommandSuggestionsHelper.isBooleanRule("bd_storm_anxiety"));
        assertTrue(CommandSuggestionsHelper.isBooleanRule("storm_anxiety"));
        assertTrue(CommandSuggestionsHelper.isBooleanRule("bd_friendly_fire_protection"));
        assertTrue(CommandSuggestionsHelper.isBooleanRule("bd_cliff_safety"));
        assertTrue(CommandSuggestionsHelper.isBooleanRule("bd_hoover_quirk_enabled"));
        assertTrue(CommandSuggestionsHelper.isBooleanRule("bdHooverQuirkEnabled"));
        assertTrue(CommandSuggestionsHelper.isBooleanRule("hooverQuirkEnabled"));

        assertTrue(CommandSuggestionsHelper.isIntegerRule("bd_horn_command_range"));
        assertTrue(CommandSuggestionsHelper.isIntegerRule("horn_command_range"));
        assertTrue(CommandSuggestionsHelper.isIntegerRule("bd_wolf_litter_max_size"));
        assertTrue(CommandSuggestionsHelper.isIntegerRule("bd_aggressive_health"));

        assertTrue(CommandSuggestionsHelper.isKnownRule("bd_nemesis_system"));
        assertFalse(CommandSuggestionsHelper.isKnownRule("non_existent_rule_xyz"));
    }

    @Test
    @DisplayName("Assert 50+ GameRules registered for tab suggestions")
    void testAllRulesCoverage() {
        assertFalse(CommandSuggestionsHelper.getAllRules().isEmpty(), "All rules list should not be empty");
        assertTrue(CommandSuggestionsHelper.getAllRules().size() >= 50, "Should register all 50+ GameRules");
        assertTrue(CommandSuggestionsHelper.getAllRules().contains("bd_cliff_safety"));
        assertTrue(CommandSuggestionsHelper.getAllRules().contains("bd_horn_command_range"));
        assertTrue(CommandSuggestionsHelper.getAllRules().contains("bd_wolf_litter_max_size"));
        assertTrue(CommandSuggestionsHelper.getAllRules().contains("bd_dog_play_fighting"));
        assertTrue(CommandSuggestionsHelper.getAllRules().contains("bd_play_penalty_minutes"));
        assertTrue(CommandSuggestionsHelper.getAllRules().contains("bd_dog_genetics_enabled"));
        assertTrue(CommandSuggestionsHelper.getAllRules().contains("bd_max_scale_deviation"));
        assertTrue(CommandSuggestionsHelper.getAllRules().contains("bd_horn_commands_enabled"));
    }

    @Test
    @DisplayName("BL-BD-023: Bridge recognizes bd_horn_commands_enabled and enforces strict bounds while permitting negative defaults")
    void testBridgeStrictBoundsAndHornRuleParity() {
        assertTrue(CommandSuggestionsHelper.isBooleanRule("bd_horn_commands_enabled"));
        assertTrue(CommandSuggestionsHelper.isBooleanRule("horn_commands_enabled"));
        assertTrue(CommandSuggestionsHelper.isBooleanRule("betterdogs:bd_horn_commands_enabled"));
        assertEquals("bd_hoover_quirk_enabled", CommandSuggestionsHelper.normalizeRuleName("bdHooverQuirkEnabled"));
        assertEquals("bd_dog_play_fight_frequency", CommandSuggestionsHelper.normalizeRuleName("playFightFrequency"));

        GameRuleCommandBridge bridge = BetterDogsCommand.getBridge();
        try {
            assertTrue(bridge.setValue(null, "bd_wolf_min_scale_percent", "0").isError(),
                    "bd_wolf_min_scale_percent = 0 must be rejected under strict bounds");
            assertTrue(bridge.setValue(null, "bd_wolf_max_scale_percent", "0").isError(),
                    "bd_wolf_max_scale_percent = 0 must be rejected under strict bounds");
            assertTrue(bridge.setValue(null, "bd_dog_play_fight_chance", "101").isError(),
                    "bd_dog_play_fight_chance = 101 must be rejected under strict bounds");
            assertTrue(bridge.setValue(null, "bd_dog_play_fight_frequency", "-1").isError(),
                    "bd_dog_play_fight_frequency = -1 must be rejected under strict bounds");
            assertTrue(bridge.setValue(null, "bd_storm_anxiety", "maybe").isError(),
                    "Invalid boolean literal must be rejected");
            assertEquals(GameRuleCommandBridge.Status.ERROR_NOT_FOUND,
                    bridge.setValue(null, "non_existent_rule_xyz", "true").getStatus());

            GameRuleCommandBridge.SetResult negAggro = bridge.setValue(null, "bd_aggressive_health", "-10");
            assertTrue(negAggro.isSuccess(), "Negative default bd_aggressive_health = -10 must be permitted");
            assertEquals(-10, negAggro.getValue());

            GameRuleCommandBridge.SetResult negPaci = bridge.setValue(null, "bd_paci_speed_percent", "-10");
            assertTrue(negPaci.isSuccess(), "Negative default bd_paci_speed_percent = -10 must be permitted");
            assertEquals(-10, negPaci.getValue());
        } finally {
            bridge.resetToDefaults(null);
        }
    }

    @Test
    @DisplayName("BL-BD-023: ensureBridgeBound() dynamically binds live GameRule handles after registration")
    void testEnsureBridgeBoundRebindsLiveGameRules() {
        BetterDogsGameRules.register();
        GameRule<Boolean> registeredStorm = BetterDogsGameRules.BD_STORM_ANXIETY;
        GameRule<Boolean> registeredHoover = BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED;
        assertNotNull(registeredStorm, "BD_STORM_ANXIETY should be registered");
        assertNotNull(registeredHoover, "BD_HOOVER_QUIRK_ENABLED should be registered");

        try {
            BetterDogsGameRules.BD_STORM_ANXIETY = null;
            BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED = null;
            BetterDogsCommand.ensureBridgeBound();
            assertNull(BetterDogsCommand.getBridge().getRuleEntry("bd_storm_anxiety").getRule(),
                    "ensureBridgeBound() should reflect unbound handle when rule identity changes");

            BetterDogsGameRules.BD_STORM_ANXIETY = registeredStorm;
            BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED = registeredHoover;
            BetterDogsCommand.ensureBridgeBound();
            assertSame(registeredStorm, BetterDogsCommand.getBridge().getRuleEntry("bd_storm_anxiety").getRule(),
                    "ensureBridgeBound() must re-bind live BD_STORM_ANXIETY handle");
            assertSame(registeredHoover, BetterDogsCommand.getBridge().getRuleEntry("bd_hoover_quirk_enabled").getRule(),
                    "ensureBridgeBound() must re-bind live BD_HOOVER_QUIRK_ENABLED handle");
        } finally {
            BetterDogsGameRules.BD_STORM_ANXIETY = registeredStorm;
            BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED = registeredHoover;
            BetterDogsCommand.ensureBridgeBound();
        }
    }
}
