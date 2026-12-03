// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
// Verified against: Minecraft 26.1.2
package net.vanillaoutsider.betterdogs.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.dasik.social.api.command.GameRuleCommandBridge;
import net.dasik.social.api.command.ModCommandDispatcher;
import net.dasik.social.api.command.UniversalCommandRegistry;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.gamerules.GameRule;
import net.vanillaoutsider.betterdogs.registry.BetterDogsGameRules;
import net.vanillaoutsider.betterdogs.util.WolfCommandHelper;

import java.util.Collection;
import java.util.Locale;

/**
 * Dedicated single-purpose Brigadier command suite adapter for /betterdogs and /bd
 * backed by DasikLibrary's UniversalCommandRegistry and GameRuleCommandBridge.
 */
public class BetterDogsCommand {

    private static final GameRuleCommandBridge BRIDGE = new GameRuleCommandBridge();
    private static GameRule<Boolean> lastStormRule;
    private static GameRule<Boolean> lastHooverRule;
    private static boolean bridgePopulated = false;

    static {
        BRIDGE.withStrictBounds(true)
                .withKeyNormalizer(BetterDogsCommand::normalizeKey)
                .registerAlias("bdhooverquirkenabled", "bd_hoover_quirk_enabled")
                .registerAlias("hooverquirkenabled", "bd_hoover_quirk_enabled")
                .registerAlias("dogplayfighting", "bd_dog_play_fighting")
                .registerAlias("doggeneticsenabled", "bd_dog_genetics_enabled")
                .registerAlias("playfightfrequency", "bd_dog_play_fight_frequency")
                .registerAlias("playfightchance", "bd_dog_play_fight_chance")
                .registerAlias("playpenaltyminutes", "bd_play_penalty_minutes")
                .registerAlias("maxscaledeviation", "bd_max_scale_deviation");
        ensureBridgeBound();
    }

    public static synchronized void ensureBridgeBound() {
        if (bridgePopulated
                && lastStormRule == BetterDogsGameRules.BD_STORM_ANXIETY
                && lastHooverRule == BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED) {
            return;
        }
        populateBridge();
        lastStormRule = BetterDogsGameRules.BD_STORM_ANXIETY;
        lastHooverRule = BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED;
        bridgePopulated = true;
    }

    public static GameRuleCommandBridge getBridge() {
        ensureBridgeBound();
        return BRIDGE;
    }

    private static String normalizeKey(String raw) {
        if (raw == null) {
            return "";
        }
        String clean = raw.trim().toLowerCase(Locale.ROOT);
        if (clean.startsWith("vanilla-outsider-better-dogs:")) {
            clean = clean.substring("vanilla-outsider-better-dogs:".length());
        } else if (clean.startsWith("betterdogs:")) {
            clean = clean.substring("betterdogs:".length());
        }
        if (clean.startsWith("bd_")) {
            clean = clean.substring("bd_".length());
        }
        return clean;
    }

    private static void populateBridge() {
        // 33 Boolean GameRules
        BRIDGE.registerBoolean("bd_storm_anxiety", BetterDogsGameRules.BD_STORM_ANXIETY, true);
        BRIDGE.registerBoolean("bd_actionbar_feedback", BetterDogsGameRules.BD_ACTIONBAR_FEEDBACK, false);
        BRIDGE.registerBoolean("bd_creeper_awareness", BetterDogsGameRules.BD_CREEPER_AWARENESS, true);
        BRIDGE.registerBoolean("bd_creeper_evasion_enabled", BetterDogsGameRules.BD_CREEPER_EVASION_ENABLED, true);
        BRIDGE.registerBoolean("bd_cliff_safety", BetterDogsGameRules.BD_CLIFF_SAFETY, true);
        BRIDGE.registerBoolean("bd_flee_low_health", BetterDogsGameRules.BD_FLEE_LOW_HEALTH, true);
        BRIDGE.registerBoolean("bd_dogs_eat_raw_food", BetterDogsGameRules.BD_DOGS_EAT_RAW_FOOD, true);
        BRIDGE.registerBoolean("bd_dogs_eat_cooked_food", BetterDogsGameRules.BD_DOGS_EAT_COOKED_FOOD, true);
        BRIDGE.registerBoolean("bd_enable_refuse_ground_food", BetterDogsGameRules.BD_ENABLE_REFUSE_GROUND_FOOD, true);
        BRIDGE.registerBoolean("bd_hoover_quirk_enabled", BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, true);
        BRIDGE.registerBoolean("bd_debugging", BetterDogsGameRules.BD_DEBUGGING, false);
        BRIDGE.registerBoolean("bd_nemesis_system", BetterDogsGameRules.BD_NEMESIS_SYSTEM, true);
        BRIDGE.registerBoolean("bd_favorite_treats", BetterDogsGameRules.BD_FAVORITE_TREATS, true);
        BRIDGE.registerBoolean("bd_pack_flanking_tactics", BetterDogsGameRules.BD_PACK_FLANKING_TACTICS, true);
        BRIDGE.registerBoolean("bd_flanking_raycast_check", BetterDogsGameRules.BD_FLANKING_RAYCAST_CHECK, true);
        BRIDGE.registerBoolean("bd_sync_owner_teleport", BetterDogsGameRules.BD_SYNC_OWNER_TELEPORT, true);
        BRIDGE.registerBoolean("bd_fast_travel_catchup", BetterDogsGameRules.BD_FAST_TRAVEL_CATCHUP, true);
        BRIDGE.registerBoolean("bd_horn_commands_enabled", BetterDogsGameRules.BD_HORN_COMMANDS_ENABLED, true);
        BRIDGE.registerBoolean("bd_friendly_fire_protection", BetterDogsGameRules.BD_FRIENDLY_FIRE, true);
        BRIDGE.registerBoolean("bd_demerit_accidental_attacks", BetterDogsGameRules.BD_DEMERIT_ACCIDENTAL_ATTACKS, true);
        BRIDGE.registerBoolean("bd_territorial_rivalry", BetterDogsGameRules.BD_TERRITORIAL_RIVALRY, true);
        BRIDGE.registerBoolean("bd_territorial_exclusive_disputes", BetterDogsGameRules.BD_TERRITORIAL_EXCLUSIVE_DISPUTES, true);
        BRIDGE.registerBoolean("bd_wild_personality_behavior", BetterDogsGameRules.BD_WILD_PERSONALITY_BEHAVIOR, true);
        BRIDGE.registerBoolean("bd_wolf_spawn_expanded_biomes", BetterDogsGameRules.BD_WOLF_SPAWN_EXPANDED_BIOMES, true);
        BRIDGE.registerBoolean("bd_dynamic_climate_variants", BetterDogsGameRules.BD_DYNAMIC_CLIMATE_VARIANTS, true);
        BRIDGE.registerBoolean("bd_fetch_enabled", BetterDogsGameRules.BD_FETCH_ENABLED, true);
        BRIDGE.registerBoolean("bd_zoomies_enabled", BetterDogsGameRules.BD_ZOOMIES_ENABLED, true);
        BRIDGE.registerBoolean("bd_allow_unrestricted_dog_riding", BetterDogsGameRules.BD_ALLOW_UNRESTRICTED_RIDING, false);
        BRIDGE.registerBoolean("bd_pacifist_guard_buffs", BetterDogsGameRules.BD_PACIFIST_GUARD_BUFFS, false);
        BRIDGE.registerBoolean("bd_enable_inbred_curing", BetterDogsGameRules.BD_ENABLE_INBRED_CURING, true);
        BRIDGE.registerBoolean("bd_show_runt_particles", BetterDogsGameRules.BD_SHOW_RUNT_PARTICLES, false);
        BRIDGE.registerBoolean("bd_dog_play_fighting", BetterDogsGameRules.BD_DOG_PLAY_FIGHTING, true);
        BRIDGE.registerBoolean("bd_dog_genetics_enabled", BetterDogsGameRules.BD_DOG_GENETICS_ENABLED, true);

        // 77 Integer GameRules (bounded & unbounded)
        BRIDGE.registerInteger("bd_dog_play_fight_frequency", BetterDogsGameRules.BD_DOG_PLAY_FIGHT_FREQUENCY, 400, 0, 72000);
        BRIDGE.registerInteger("bd_dog_play_fight_chance", BetterDogsGameRules.BD_DOG_PLAY_FIGHT_CHANCE, 100, 0, 100);
        registerUnboundedInt("bd_play_penalty_minutes", BetterDogsGameRules.BD_PLAY_PENALTY_MINUTES, 10);
        registerUnboundedInt("bd_max_scale_deviation", BetterDogsGameRules.BD_MAX_SCALE_DEVIATION, 30);
        registerUnboundedInt("bd_refuse_ground_food_chance", BetterDogsGameRules.BD_REFUSE_GROUND_FOOD_CHANCE, 30);
        registerUnboundedInt("bd_nemesis_duration_days", BetterDogsGameRules.BD_NEMESIS_DURATION_DAYS, 3);
        registerUnboundedInt("bd_horn_command_range", BetterDogsGameRules.BD_HORN_COMMAND_RANGE, 64);
        registerUnboundedInt("bd_horn_pathing_timeout", BetterDogsGameRules.BD_HORN_PATHING_TIMEOUT, 300);
        registerUnboundedInt("bd_horn_override_duration", BetterDogsGameRules.BD_HORN_OVERRIDE_DURATION, 600);
        registerUnboundedInt("bd_fetch_range", BetterDogsGameRules.BD_FETCH_RANGE, 16);
        registerUnboundedInt("bd_zoomies_duration_ticks", BetterDogsGameRules.BD_ZOOMIES_DURATION_TICKS, 160);
        registerUnboundedInt("bd_aggressive_health", BetterDogsGameRules.BD_AGGRO_HEALTH, -10);
        registerUnboundedInt("bd_aggro_speed_percent", BetterDogsGameRules.BD_AGGRO_SPEED_PCT, 15);
        registerUnboundedInt("bd_aggro_dmg_percent", BetterDogsGameRules.BD_AGGRO_DMG_PCT, 15);
        registerUnboundedInt("bd_aggro_follow_start", BetterDogsGameRules.BD_AGGRO_FOLLOW_START, 25);
        registerUnboundedInt("bd_aggro_chase_dist", BetterDogsGameRules.BD_AGGRO_CHASE_DIST, 50);
        registerUnboundedInt("bd_aggro_detect_range", BetterDogsGameRules.BD_AGGRO_DETECT_RANGE, 20);
        registerUnboundedInt("bd_aggro_flee_chance", BetterDogsGameRules.BD_AGGRO_FLEE_CHANCE, 10);
        registerUnboundedInt("bd_paci_health", BetterDogsGameRules.BD_PACI_HEALTH, 20);
        registerUnboundedInt("bd_paci_speed_percent", BetterDogsGameRules.BD_PACI_SPEED_PCT, -10);
        registerUnboundedInt("bd_paci_dmg_percent", BetterDogsGameRules.BD_PACI_DMG_PCT, -15);
        registerUnboundedInt("bd_paci_knockback_percent", BetterDogsGameRules.BD_PACI_KNOCKBACK_PCT, 50);
        registerUnboundedInt("bd_paci_follow_start", BetterDogsGameRules.BD_PACI_FOLLOW_START, 5);
        registerUnboundedInt("bd_paci_flee_chance", BetterDogsGameRules.BD_PACI_FLEE_CHANCE, 100);
        registerUnboundedInt("bd_normal_follow_start", BetterDogsGameRules.BD_NORMAL_FOLLOW_START, 10);
        registerUnboundedInt("bd_normal_speed_percent", BetterDogsGameRules.BD_NORMAL_SPEED_PCT, 0);
        registerUnboundedInt("bd_normal_dmg_percent", BetterDogsGameRules.BD_NORMAL_DMG_PCT, 0);
        registerUnboundedInt("bd_normal_health", BetterDogsGameRules.BD_NORMAL_HEALTH, 0);
        registerUnboundedInt("bd_normal_flee_chance", BetterDogsGameRules.BD_NORMAL_FLEE_CHANCE, 50);
        registerUnboundedInt("bd_baby_mischief_permille", BetterDogsGameRules.BD_BABY_MISCHIEF_PERMILLE, 25);
        registerUnboundedInt("bd_howl_chance", BetterDogsGameRules.BD_HOWL_CHANCE, 10);
        registerUnboundedInt("bd_pack_spread", BetterDogsGameRules.BD_PACK_SPREAD, 8);
        registerUnboundedInt("bd_gift_feed_threshold", BetterDogsGameRules.BD_GIFT_FEED_THRESHOLD, 3);
        registerUnboundedInt("bd_gift_interaction_cooldown", BetterDogsGameRules.BD_GIFT_INTERACTION_COOLDOWN, 6000);
        BRIDGE.registerInteger("bd_wolf_min_scale_percent", BetterDogsGameRules.BD_WOLF_MIN_SCALE_PERCENT, 70, 1, Integer.MAX_VALUE);
        BRIDGE.registerInteger("bd_wolf_max_scale_percent", BetterDogsGameRules.BD_WOLF_MAX_SCALE_PERCENT, 145, 1, Integer.MAX_VALUE);
        registerUnboundedInt("bd_blood_feud_percent", BetterDogsGameRules.BD_BLOOD_FEUD_PERCENT, 5);
        registerUnboundedInt("bd_baby_retaliate_percent", BetterDogsGameRules.BD_BABY_RETALIATE_PERCENT, 50);
        registerUnboundedInt("bd_wild_hunt_health_threshold", BetterDogsGameRules.BD_WILD_HUNT_HEALTH_THRESHOLD, 50);
        registerUnboundedInt("bd_terr_aa_war", BetterDogsGameRules.BD_TERR_AA_WAR, 80);
        registerUnboundedInt("bd_terr_aa_merge", BetterDogsGameRules.BD_TERR_AA_MERGE, 0);
        registerUnboundedInt("bd_terr_an_war", BetterDogsGameRules.BD_TERR_AN_WAR, 50);
        registerUnboundedInt("bd_terr_an_merge", BetterDogsGameRules.BD_TERR_AN_MERGE, 0);
        registerUnboundedInt("bd_terr_ap_war", BetterDogsGameRules.BD_TERR_AP_WAR, 20);
        registerUnboundedInt("bd_terr_ap_merge", BetterDogsGameRules.BD_TERR_AP_MERGE, 80);
        registerUnboundedInt("bd_terr_nn_war", BetterDogsGameRules.BD_TERR_NN_WAR, 20);
        registerUnboundedInt("bd_terr_nn_merge", BetterDogsGameRules.BD_TERR_NN_MERGE, 80);
        registerUnboundedInt("bd_terr_np_war", BetterDogsGameRules.BD_TERR_NP_WAR, 0);
        registerUnboundedInt("bd_terr_np_merge", BetterDogsGameRules.BD_TERR_NP_MERGE, 100);
        registerUnboundedInt("bd_terr_pp_war", BetterDogsGameRules.BD_TERR_PP_WAR, 0);
        registerUnboundedInt("bd_terr_pp_merge", BetterDogsGameRules.BD_TERR_PP_MERGE, 100);
        registerUnboundedInt("bd_territorial_fatal_chance", BetterDogsGameRules.BD_TERRITORIAL_FATAL_CHANCE, 10);
        registerUnboundedInt("bd_territorial_search_radius", BetterDogsGameRules.BD_TERRITORIAL_SEARCH_RADIUS, 32);
        registerUnboundedInt("bd_wolf_pack_cluster_size", BetterDogsGameRules.BD_WOLF_PACK_CLUSTER_SIZE, 6);
        registerUnboundedInt("bd_wolf_spawn_density_boost", BetterDogsGameRules.BD_WOLF_SPAWN_DENSITY_BOOST, 100);
        registerUnboundedInt("bd_wolf_spawn_multiplier_percent", BetterDogsGameRules.BD_WOLF_SPAWN_MULTIPLIER_PCT, 150);
        registerUnboundedInt("bd_wolf_spawn_group_min", BetterDogsGameRules.BD_WOLF_SPAWN_GROUP_MIN, 4);
        registerUnboundedInt("bd_wolf_spawn_group_max", BetterDogsGameRules.BD_WOLF_SPAWN_GROUP_MAX, 8);
        registerUnboundedInt("bd_spawn_normal_percent", BetterDogsGameRules.BD_SPAWN_NORMAL_PERCENT, 60);
        registerUnboundedInt("bd_spawn_aggro_percent", BetterDogsGameRules.BD_SPAWN_AGGRO_PERCENT, 20);
        registerUnboundedInt("bd_spawn_paci_percent", BetterDogsGameRules.BD_SPAWN_PACI_PERCENT, 20);
        registerUnboundedInt("bd_breed_same_chance", BetterDogsGameRules.BD_BREED_SAME_CHANCE, 80);
        registerUnboundedInt("bd_breed_same_other_chance", BetterDogsGameRules.BD_BREED_SAME_OTHER_CHANCE, 10);
        registerUnboundedInt("bd_breed_mixed_dominant_chance", BetterDogsGameRules.BD_BREED_MIXED_DOMINANT_CHANCE, 40);
        registerUnboundedInt("bd_breed_mixed_recessive_chance", BetterDogsGameRules.BD_BREED_MIXED_RECESSIVE_CHANCE, 40);
        registerUnboundedInt("bd_breed_diluted_normal_chance", BetterDogsGameRules.BD_BREED_DILUTED_NORMAL_CHANCE, 50);
        registerUnboundedInt("bd_breed_diluted_other_chance", BetterDogsGameRules.BD_BREED_DILUTED_OTHER_CHANCE, 25);
        registerUnboundedInt("bd_wolf_litter_max_size", BetterDogsGameRules.BD_WOLF_LITTER_MAX_SIZE, 4);
        registerUnboundedInt("bd_wolf_litter_extra_chance", BetterDogsGameRules.BD_WOLF_LITTER_EXTRA_CHANCE, 30);
        registerUnboundedInt("bd_particle_density", BetterDogsGameRules.BD_PARTICLE_DENSITY, 5);
        registerUnboundedInt("bd_guard_patrol_range_aggressive", BetterDogsGameRules.BD_GUARD_PATROL_RANGE_AGGRESSIVE, 8);
        registerUnboundedInt("bd_guard_patrol_range_normal", BetterDogsGameRules.BD_GUARD_PATROL_RANGE_NORMAL, 6);
        registerUnboundedInt("bd_guard_patrol_range_pacifist", BetterDogsGameRules.BD_GUARD_PATROL_RANGE_PACIFIST, 4);
        registerUnboundedInt("bd_tamed_pack_spread_multiplier", BetterDogsGameRules.BD_TAMED_PACK_SPREAD_MULTIPLIER, 100);
        registerUnboundedInt("bd_tamed_pack_spread_max", BetterDogsGameRules.BD_TAMED_PACK_SPREAD_MAX, 100);
        registerUnboundedInt("bd_wild_pack_spread_multiplier", BetterDogsGameRules.BD_WILD_PACK_SPREAD_MULTIPLIER, 100);
        registerUnboundedInt("bd_wild_pack_spread_max", BetterDogsGameRules.BD_WILD_PACK_SPREAD_MAX, 100);
    }

    private static void registerUnboundedInt(String key, GameRule<Integer> rule, int defaultValue) {
        BRIDGE.registerInteger(key, rule, defaultValue, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public static void registerSuite() {
        ensureBridgeBound();
        ModCommandDispatcher.registerSuite("betterdogs", builder -> {
            ensureBridgeBound();
            configureBuilder(builder);
        });
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        ensureBridgeBound();
        UniversalCommandRegistry.Builder builder = UniversalCommandRegistry.builder("betterdogs", dispatcher);
        configureBuilder(builder);
        builder.register();
    }

    private static void configureBuilder(UniversalCommandRegistry.Builder builder) {
        builder.withRootLiteral("betterdogs")
                .withAlias("bd")
                .withModName("Better Dogs")
                .withBridge(getBridge())
                .withRootHintBuilder(BetterDogsCommandHelpBuilder::buildRootHint)
                .withHelpBuilder(lit -> Component.empty()
                        .append(BetterDogsCommandHelpBuilder.buildHelpMessage(lit))
                        .append(Component.literal("\n"))
                        .append(BetterDogsSupportFooter.build()))
                .withCustomStatus(BetterDogsCommand::buildStatusMessage)
                .withSuppressBridgeStatusDump(true)
                .withReloadAction(server -> {})
                .withCustomSubcommand(buildInspectSubcommand())
                .withCustomSubcommand(buildDebugSubcommand());
    }

    private static LiteralArgumentBuilder<CommandSourceStack> buildInspectSubcommand() {
        return Commands.literal("inspect")
                .requires(Commands.hasPermission(Commands.LEVEL_ALL))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .executes(context -> WolfCommandHelper.inspectTargets(
                                context.getSource(),
                                EntityArgument.getEntities(context, "targets")
                        )));
    }

    private static LiteralArgumentBuilder<CommandSourceStack> buildDebugSubcommand() {
        return Commands.literal("debug")
                .requires(source -> Commands.LEVEL_GAMEMASTERS.check(source.permissions()))
                .then(Commands.literal("personality")
                        .then(Commands.argument("targets", EntityArgument.entities())
                                .then(Commands.argument("type", StringArgumentType.word())
                                        .executes(context -> {
                                            if (!isDebugEnabled(context.getSource())) return 0;
                                            Collection<? extends Entity> targets = EntityArgument.getEntities(context, "targets");
                                            String type = StringArgumentType.getString(context, "type");
                                            return WolfCommandHelper.setPersonality(context.getSource(), targets, type);
                                        })
                                )
                        )
                )
                .then(Commands.literal("action")
                        .then(Commands.argument("targets", EntityArgument.entities())
                                .then(Commands.argument("actionType", StringArgumentType.word())
                                        .executes(context -> {
                                            if (!isDebugEnabled(context.getSource())) return 0;
                                            Collection<? extends Entity> targets = EntityArgument.getEntities(context, "targets");
                                            String actionType = StringArgumentType.getString(context, "actionType");
                                            return WolfCommandHelper.executeAction(context.getSource(), targets, actionType, null);
                                        })
                                        .then(Commands.argument("secondaryTarget", EntityArgument.entity())
                                                .executes(context -> {
                                                    if (!isDebugEnabled(context.getSource())) return 0;
                                                    Collection<? extends Entity> targets = EntityArgument.getEntities(context, "targets");
                                                    String actionType = StringArgumentType.getString(context, "actionType");
                                                    Entity secondaryTarget = EntityArgument.getEntity(context, "secondaryTarget");
                                                    return WolfCommandHelper.executeAction(context.getSource(), targets, actionType, secondaryTarget);
                                                })
                                        )
                                )
                        )
                )
                .then(Commands.literal("territory")
                        .executes(context -> {
                            if (!isDebugEnabled(context.getSource())) return 0;
                            return WolfCommandHelper.spawnTerritoryScenario(context.getSource());
                        })
                );
    }

    private static boolean isDebugEnabled(CommandSourceStack source) {
        if (!BetterDogsGameRules.getBoolean(source.getLevel(), BetterDogsGameRules.BD_DEBUGGING, false)) {
            source.sendFailure(Component.literal("Better Dogs debugging is currently disabled. Enable it via GameRules: /gamerule betterdogs:bd_debugging true"));
            return false;
        }
        return true;
    }

    private static Component buildStatusMessage(ServerLevel level) {
        StringBuilder sb = new StringBuilder();
        sb.append("§6=== Better Dogs Companion Status ===§r\n");

        sb.append("§e[Personalities & Stats]§r\n");
        sb.append(" §7Aggro: §fHP ").append(BetterDogsGameRules.getInt(level, BetterDogsGameRules.BD_AGGRO_HEALTH, -10))
                .append(", SPD +").append(BetterDogsGameRules.getInt(level, BetterDogsGameRules.BD_AGGRO_SPEED_PCT, 15))
                .append("%, DMG +").append(BetterDogsGameRules.getInt(level, BetterDogsGameRules.BD_AGGRO_DMG_PCT, 15)).append("%\n");
        sb.append(" §7Pacifist: §fHP +").append(BetterDogsGameRules.getInt(level, BetterDogsGameRules.BD_PACI_HEALTH, 20))
                .append(", SPD ").append(BetterDogsGameRules.getInt(level, BetterDogsGameRules.BD_PACI_SPEED_PCT, -10))
                .append("%, DMG ").append(BetterDogsGameRules.getInt(level, BetterDogsGameRules.BD_PACI_DMG_PCT, -15)).append("%\n");

        sb.append("§e[Environmental & Safety]§r\n");
        sb.append(" §7Storm Anxiety: ").append(formatBool(BetterDogsGameRules.getBoolean(level, BetterDogsGameRules.BD_STORM_ANXIETY, true)))
                .append(" §7| Cliff Safety: ").append(formatBool(BetterDogsGameRules.getBoolean(level, BetterDogsGameRules.BD_CLIFF_SAFETY, true)))
                .append(" §7| Creeper Evasion: ").append(formatBool(BetterDogsGameRules.getBoolean(level, BetterDogsGameRules.BD_CREEPER_EVASION_ENABLED, true))).append("\n");
        sb.append(" §7Friendly Fire Protection: ").append(formatBool(BetterDogsGameRules.getBoolean(level, BetterDogsGameRules.BD_FRIENDLY_FIRE, true)))
                .append(" §7| Actionbar Subtitles: ").append(formatBool(BetterDogsGameRules.getBoolean(level, BetterDogsGameRules.BD_ACTIONBAR_FEEDBACK, false))).append("\n");

        sb.append("§e[Tactics & Utilities]§r\n");
        sb.append(" §7Goat Horn Range: §a").append(BetterDogsGameRules.getInt(level, BetterDogsGameRules.BD_HORN_COMMAND_RANGE, 64)).append(" blocks§r")
                .append(" §7| Flanking Tactics: ").append(formatBool(BetterDogsGameRules.getBoolean(level, BetterDogsGameRules.BD_PACK_FLANKING_TACTICS, true)))
                .append(" §7| Nemesis Memory: ").append(formatBool(BetterDogsGameRules.getBoolean(level, BetterDogsGameRules.BD_NEMESIS_SYSTEM, true))).append("\n");

        sb.append("§e[Genetics & Breeding]§r\n");
        sb.append(" §7Max Litter Size: §a").append(BetterDogsGameRules.getInt(level, BetterDogsGameRules.BD_WOLF_LITTER_MAX_SIZE, 4))
                .append(" §7| Scale Range: §a").append(BetterDogsGameRules.getInt(level, BetterDogsGameRules.BD_WOLF_MIN_SCALE_PERCENT, 70)).append("%-")
                .append(BetterDogsGameRules.getInt(level, BetterDogsGameRules.BD_WOLF_MAX_SCALE_PERCENT, 145)).append("%§r")
                .append(" §7| Genetics: ").append(formatBool(BetterDogsGameRules.getBoolean(level, BetterDogsGameRules.BD_DOG_GENETICS_ENABLED, true)))
                .append(" §7| Autonomous Feeding: ").append(formatBool(BetterDogsGameRules.getBoolean(level, BetterDogsGameRules.BD_DOGS_EAT_RAW_FOOD, true)))
                .append(" §7| Hoover Quirk: ").append(formatBool(BetterDogsGameRules.isHooverQuirkEnabled(level)));

        return Component.empty()
                .append(Component.literal(sb.toString()))
                .append(Component.literal("\n"))
                .append(BetterDogsSupportFooter.build());
    }

    private static String formatBool(boolean val) {
        return val ? "§aEnabled§r" : "§cDisabled§r";
    }
}
