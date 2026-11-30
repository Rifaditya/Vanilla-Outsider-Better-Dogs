// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
// Verified against: Minecraft 26.1.2
package net.vanillaoutsider.betterdogs.registry;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.gamerules.GameRuleType;
import net.minecraft.world.level.gamerules.GameRuleTypeVisitor;
import net.dasik.social.api.gamerule.DynamicGameRuleManager;
import net.vanillaoutsider.betterdogs.config.BetterDogsConfig;

public class BetterDogsGameRules {

    // Single unified category
    public static final GameRuleCategory BETTER_DOGS = GameRuleCategory
            .register(Identifier.fromNamespaceAndPath("vanilla-outsider-better-dogs", "better_dogs"));



    // ====================================================================================
    // RULES
    // ====================================================================================

    // --- General ---
    public static GameRule<Boolean> BD_STORM_ANXIETY;
    public static GameRule<Boolean> BD_CREEPER_AWARENESS;
    public static GameRule<Boolean> BD_CREEPER_EVASION_ENABLED;
    public static GameRule<Boolean> BD_PACK_FLANKING_TACTICS;
    public static GameRule<Boolean> BD_CLIFF_SAFETY;
    public static GameRule<Boolean> BD_FLEE_LOW_HEALTH;
    public static GameRule<Boolean> BD_DOGS_EAT_RAW_FOOD;
    public static GameRule<Boolean> BD_DOGS_EAT_COOKED_FOOD;
    public static GameRule<Boolean> BD_ENABLE_REFUSE_GROUND_FOOD;
    public static GameRule<Integer> BD_REFUSE_GROUND_FOOD_CHANCE;
    public static GameRule<Boolean> BD_HOOVER_QUIRK_ENABLED;
    public static GameRule<Boolean> BD_DEBUGGING;
    public static GameRule<Boolean> BD_NEMESIS_SYSTEM;
    public static GameRule<Integer> BD_NEMESIS_DURATION_DAYS;
    public static GameRule<Boolean> BD_FAVORITE_TREATS;
    public static GameRule<Boolean> BD_FLANKING_RAYCAST_CHECK;
    public static GameRule<Boolean> BD_SYNC_OWNER_TELEPORT;
    public static GameRule<Boolean> BD_FAST_TRAVEL_CATCHUP;
    public static GameRule<Boolean> BD_HORN_COMMANDS_ENABLED;
    public static GameRule<Integer> BD_HORN_COMMAND_RANGE;
    public static GameRule<Integer> BD_HORN_PATHING_TIMEOUT;
    public static GameRule<Integer> BD_HORN_OVERRIDE_DURATION;
    public static GameRule<Boolean> BD_FETCH_ENABLED;
    public static GameRule<Integer> BD_FETCH_RANGE;
    public static GameRule<Boolean> BD_ZOOMIES_ENABLED;
    public static GameRule<Integer> BD_ZOOMIES_DURATION_TICKS;
    public static GameRule<Boolean> BD_ACTIONBAR_FEEDBACK;
    public static GameRule<Boolean> BD_WOLVES_SEEK_WATER_ON_FIRE;
    public static GameRule<Boolean> BD_WOLVES_BREAK_SIT_ON_FIRE;

    // --- Social / Play Sparring ---
    public static GameRule<Boolean> BD_DOG_PLAY_FIGHTING;
    public static GameRule<Integer> BD_DOG_PLAY_FIGHT_FREQUENCY;
    public static GameRule<Integer> BD_DOG_PLAY_FIGHT_CHANCE;
    public static GameRule<Integer> BD_PLAY_PENALTY_MINUTES;
    public static GameRule<Boolean> BD_DOG_PLAY_CHOREOGRAPHY_ENABLED;
    public static GameRule<Integer> BD_PLAY_CHOREOGRAPHY_FREQUENCY;
    public static GameRule<Integer> BD_MAX_PLAY_DISTANCE;

    // --- Player ---
    public static GameRule<Boolean> BD_FRIENDLY_FIRE;

    // --- Aggressive Personality ---
    public static GameRule<Integer> BD_AGGRO_HEALTH;
    public static GameRule<Integer> BD_AGGRO_SPEED_PCT;
    public static GameRule<Integer> BD_AGGRO_DMG_PCT;
    public static GameRule<Integer> BD_AGGRO_FOLLOW_START;
    public static GameRule<Integer> BD_AGGRO_CHASE_DIST;
    public static GameRule<Integer> BD_AGGRO_DETECT_RANGE;
    public static GameRule<Integer> BD_AGGRO_FLEE_CHANCE;

    // --- Pacifist Personality ---
    public static GameRule<Integer> BD_PACI_HEALTH;
    public static GameRule<Integer> BD_PACI_SPEED_PCT;
    public static GameRule<Integer> BD_PACI_DMG_PCT;
    public static GameRule<Integer> BD_PACI_KNOCKBACK_PCT;
    public static GameRule<Integer> BD_PACI_FOLLOW_START;
    public static GameRule<Integer> BD_PACI_FLEE_CHANCE;

    // --- Normal Personality ---
    public static GameRule<Integer> BD_NORMAL_FOLLOW_START;
    public static GameRule<Integer> BD_NORMAL_SPEED_PCT;
    public static GameRule<Integer> BD_NORMAL_DMG_PCT;
    public static GameRule<Integer> BD_NORMAL_HEALTH;
    public static GameRule<Integer> BD_NORMAL_FLEE_CHANCE;

    // --- Personality Archetypes (BL-BD-013) ---
    public static GameRule<Boolean> BD_ARCHETYPES_ENABLED;
    public static GameRule<Integer> BD_ARCHETYPE_DISTRIBUTION_MODE;

    // --- Canine Explosive Reflex (BL-BD-006) ---
    public static GameRule<Boolean> BD_CANINE_EXPLOSIVE_REFLEX_ENABLED;
    public static GameRule<Integer> BD_HAZARD_FLEE_RADIUS;
    public static GameRule<Integer> BD_FLEE_SPEED_MULTIPLIER;

    // --- Ballistic Evasion Reflex (BL-BD-020) ---
    public static GameRule<Boolean> BD_BALLISTIC_EVASION_ENABLED;
    public static GameRule<Integer> BD_EVASION_REACTION_TICKS;
    public static GameRule<Integer> BD_EVASION_LATERAL_IMPULSE;

    // --- Ballistic Interceptor (BL-BD-021) ---
    public static GameRule<Boolean> BD_PROJECTILE_INTERCEPT;
    public static GameRule<Integer> BD_INTERCEPTOR_OWNER_HEALTH_THRESHOLD;

    // --- Misc ---
    public static GameRule<Integer> BD_BABY_MISCHIEF_PERMILLE;
    public static GameRule<Integer> BD_HOWL_CHANCE;
    public static GameRule<Integer> BD_PACK_SPREAD;
    public static GameRule<Integer> BD_GIFT_FEED_THRESHOLD;
    public static GameRule<Integer> BD_GIFT_INTERACTION_COOLDOWN;
    public static GameRule<Boolean> BD_DEMERIT_ACCIDENTAL_ATTACKS;
    public static GameRule<Integer> BD_WOLF_MIN_SCALE_PERCENT;
    public static GameRule<Integer> BD_WOLF_MAX_SCALE_PERCENT;

    // --- Correction/Retaliation ---
    public static GameRule<Integer> BD_BLOOD_FEUD_PERCENT;
    public static GameRule<Integer> BD_BABY_RETALIATE_PERCENT;
    public static GameRule<Integer> BD_WILD_HUNT_HEALTH_THRESHOLD;

    // --- Territorial ---
    public static GameRule<Boolean> BD_TERRITORIAL_RIVALRY;
    public static GameRule<Integer> BD_TERR_AA_WAR;
    public static GameRule<Integer> BD_TERR_AA_MERGE;
    public static GameRule<Integer> BD_TERR_AN_WAR;
    public static GameRule<Integer> BD_TERR_AN_MERGE;
    public static GameRule<Integer> BD_TERR_AP_WAR;
    public static GameRule<Integer> BD_TERR_AP_MERGE;
    public static GameRule<Integer> BD_TERR_NN_WAR;
    public static GameRule<Integer> BD_TERR_NN_MERGE;
    public static GameRule<Integer> BD_TERR_NP_WAR;
    public static GameRule<Integer> BD_TERR_NP_MERGE;
    public static GameRule<Integer> BD_TERR_PP_WAR;
    public static GameRule<Integer> BD_TERR_PP_MERGE;
    public static GameRule<Integer> BD_TERRITORIAL_FATAL_CHANCE;
    public static GameRule<Boolean> BD_TERRITORIAL_EXCLUSIVE_DISPUTES;
    public static GameRule<Boolean> BD_WILD_PERSONALITY_BEHAVIOR;
    public static GameRule<Integer> BD_TERRITORIAL_SEARCH_RADIUS;

    // --- Spawning ---
    public static GameRule<Integer> BD_WOLF_PACK_CLUSTER_SIZE;
    public static GameRule<Integer> BD_WOLF_SPAWN_DENSITY_BOOST;
    public static GameRule<Integer> BD_WOLF_SPAWN_MULTIPLIER_PCT;
    public static GameRule<Integer> BD_WOLF_SPAWN_GROUP_MIN;
    public static GameRule<Integer> BD_WOLF_SPAWN_GROUP_MAX;
    public static GameRule<Boolean> BD_WOLF_SPAWN_EXPANDED_BIOMES;
    public static GameRule<Boolean> BD_DYNAMIC_CLIMATE_VARIANTS;

    // --- Breeding Genetics ---
    public static GameRule<Boolean> BD_DOG_GENETICS_ENABLED;
    public static GameRule<Integer> BD_MAX_SCALE_DEVIATION;
    public static GameRule<Integer> BD_BREED_SAME_CHANCE;
    public static GameRule<Integer> BD_BREED_SAME_OTHER_CHANCE;
    public static GameRule<Integer> BD_BREED_MIXED_DOMINANT_CHANCE;
    public static GameRule<Integer> BD_BREED_MIXED_RECESSIVE_CHANCE;
    public static GameRule<Integer> BD_BREED_DILUTED_NORMAL_CHANCE;
    public static GameRule<Integer> BD_BREED_DILUTED_OTHER_CHANCE;
    public static GameRule<Integer> BD_WOLF_LITTER_MAX_SIZE;
    public static GameRule<Integer> BD_WOLF_LITTER_EXTRA_CHANCE;

    // --- Taming Chances ---
    public static GameRule<Integer> BD_SPAWN_NORMAL_PERCENT;
    public static GameRule<Integer> BD_SPAWN_AGGRO_PERCENT;
    public static GameRule<Integer> BD_SPAWN_PACI_PERCENT;

    // --- Guard Mode ---
    public static GameRule<Boolean> BD_PACIFIST_GUARD_BUFFS;
    public static GameRule<Boolean> BD_ENABLE_INBRED_CURING;
    public static GameRule<Boolean> BD_SHOW_RUNT_PARTICLES;
    public static GameRule<Integer> BD_PARTICLE_DENSITY;
    public static GameRule<Integer> BD_GUARD_PATROL_RANGE_AGGRESSIVE;
    public static GameRule<Integer> BD_GUARD_PATROL_RANGE_NORMAL;
    public static GameRule<Integer> BD_GUARD_PATROL_RANGE_PACIFIST;

    // --- Pack Spread Scaling ---
    public static GameRule<Integer> BD_TAMED_PACK_SPREAD_MULTIPLIER;
    public static GameRule<Integer> BD_TAMED_PACK_SPREAD_MAX;
    public static GameRule<Integer> BD_WILD_PACK_SPREAD_MULTIPLIER;
    public static GameRule<Integer> BD_WILD_PACK_SPREAD_MAX;

    // --- Commands / Sitting ---
    public static GameRule<Boolean> BD_ALLOW_UNRESTRICTED_RIDING;

    public static void register() {
        BetterDogsConfig config = BetterDogsConfig.get();



        BD_STORM_ANXIETY = registerBoolean("betterdogs:bd_storm_anxiety", BETTER_DOGS,
                config.getEnableStormAnxiety());
        BD_CREEPER_EVASION_ENABLED = registerBoolean("betterdogs:bd_creeper_evasion_enabled", BETTER_DOGS, true);
        BD_CLIFF_SAFETY = registerBoolean("betterdogs:bd_cliff_safety", BETTER_DOGS,
                config.getEnableCliffSafety());
        BD_FLEE_LOW_HEALTH = registerBoolean("betterdogs:bd_flee_low_health", BETTER_DOGS,
                config.getEnableFleeLowHealth());
        BD_DOGS_EAT_RAW_FOOD = registerBoolean("betterdogs:bd_dogs_eat_raw_food", BETTER_DOGS,
                config.getEnableDogsEatRawGroundFood());
        BD_DOGS_EAT_COOKED_FOOD = registerBoolean("betterdogs:bd_dogs_eat_cooked_food", BETTER_DOGS,
                config.getEnableDogsEatCookedGroundFood());
        BD_ENABLE_REFUSE_GROUND_FOOD = registerBoolean("betterdogs:bd_enable_refuse_ground_food", BETTER_DOGS,
                config.getEnableRefuseGroundFood());
        BD_REFUSE_GROUND_FOOD_CHANCE = registerInteger("betterdogs:bd_refuse_ground_food_chance", BETTER_DOGS,
                config.getRefuseGroundFoodChance());
        BD_HOOVER_QUIRK_ENABLED = registerBoolean("betterdogs:bd_hoover_quirk_enabled", BETTER_DOGS,
                config != null ? config.getEnableHooverQuirk() : true);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:bdHooverQuirkEnabled", BD_HOOVER_QUIRK_ENABLED);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:hooverQuirkEnabled", BD_HOOVER_QUIRK_ENABLED);
        BD_FRIENDLY_FIRE = registerBoolean("betterdogs:bd_friendly_fire_protection", BETTER_DOGS,
                config.getEnableFriendlyFireProtection());
        BD_CREEPER_AWARENESS = registerBoolean("betterdogs:bd_creeper_awareness",
                BETTER_DOGS, BetterDogsConfig.get().creeperAwareness);
        
        BD_PACK_FLANKING_TACTICS = registerBoolean("betterdogs:bd_pack_flanking_tactics",
                BETTER_DOGS, BetterDogsConfig.get().enablePackFlankingTactics);
        BD_FLANKING_RAYCAST_CHECK = registerBoolean("betterdogs:bd_flanking_raycast_check",
                BETTER_DOGS, true);
        BD_DEBUGGING = registerBoolean("betterdogs:bd_debugging", BETTER_DOGS, false);
        BD_NEMESIS_SYSTEM = registerBoolean("betterdogs:bd_nemesis_system", BETTER_DOGS, true);
        BD_NEMESIS_DURATION_DAYS = registerInteger("betterdogs:bd_nemesis_duration_days", BETTER_DOGS, 3);
        BD_FAVORITE_TREATS = registerBoolean("betterdogs:bd_favorite_treats", BETTER_DOGS, BetterDogsConfig.get().enableFavoriteTreats);
        BD_SYNC_OWNER_TELEPORT = registerBoolean("betterdogs:bd_sync_owner_teleport", BETTER_DOGS, true);
        BD_FAST_TRAVEL_CATCHUP = registerBoolean("betterdogs:bd_fast_travel_catchup", BETTER_DOGS, true);
        BD_HORN_COMMANDS_ENABLED = registerBoolean("betterdogs:bd_horn_commands_enabled", BETTER_DOGS,
                BetterDogsConfig.get().enableHornCommands);
        BD_HORN_COMMAND_RANGE = registerInteger("betterdogs:bd_horn_command_range", BETTER_DOGS, 64);
        BD_HORN_PATHING_TIMEOUT = registerInteger("betterdogs:bd_horn_pathing_timeout", BETTER_DOGS, 400);
        BD_HORN_OVERRIDE_DURATION = registerInteger("betterdogs:bd_horn_override_duration", BETTER_DOGS, 600);
        BD_FETCH_ENABLED = registerBoolean("betterdogs:bd_fetch_enabled", BETTER_DOGS, true);
        BD_FETCH_RANGE = registerInteger("betterdogs:bd_fetch_range", BETTER_DOGS, 16);
        BD_ZOOMIES_ENABLED = registerBoolean("betterdogs:bd_zoomies_enabled", BETTER_DOGS, true);
        BD_ZOOMIES_DURATION_TICKS = registerInteger("betterdogs:bd_zoomies_duration_ticks", BETTER_DOGS, 160);
        BD_WOLVES_SEEK_WATER_ON_FIRE = registerBoolean("betterdogs:bd_wolves_seek_water_on_fire", BETTER_DOGS, true);
        BD_WOLVES_BREAK_SIT_ON_FIRE = registerBoolean("betterdogs:bd_wolves_break_sit_on_fire", BETTER_DOGS, true);
        BD_DOG_PLAY_FIGHTING = registerBoolean("betterdogs:bd_dog_play_fighting", BETTER_DOGS, true);
        BD_DOG_PLAY_FIGHT_FREQUENCY = DynamicGameRuleManager.integerRule("betterdogs:bd_dog_play_fight_frequency", BETTER_DOGS,
                config != null ? config.getPlayFightFrequency() : 400)
                .range(0, 72000).register();
        BD_DOG_PLAY_FIGHT_CHANCE = DynamicGameRuleManager.integerRule("betterdogs:bd_dog_play_fight_chance", BETTER_DOGS,
                config != null ? config.getPlayFightChance() : 100)
                .range(0, 100).register();
        BD_PLAY_PENALTY_MINUTES = DynamicGameRuleManager.integerRule("betterdogs:bd_play_penalty_minutes", BETTER_DOGS, 10)
                .range(0, Integer.MAX_VALUE).register();
        BD_DOG_PLAY_CHOREOGRAPHY_ENABLED = registerBoolean("betterdogs:bd_dog_play_choreography_enabled", BETTER_DOGS,
                config != null ? config.dogPlayChoreographyEnabled : true);
        BD_PLAY_CHOREOGRAPHY_FREQUENCY = registerInteger("betterdogs:bd_play_choreography_frequency", BETTER_DOGS,
                config != null ? config.playChoreographyFrequency : 2400, 20, 72000);
        BD_MAX_PLAY_DISTANCE = registerInteger("betterdogs:bd_max_play_distance", BETTER_DOGS,
                config != null ? config.maxPlayDistance : 16, 4, 128);

        DynamicGameRuleManager.getDynamicRules().put("betterdogs:playFightFrequency", BD_DOG_PLAY_FIGHT_FREQUENCY);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:playFightChance", BD_DOG_PLAY_FIGHT_CHANCE);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:dogPlayChoreographyEnabled", BD_DOG_PLAY_CHOREOGRAPHY_ENABLED);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:playChoreographyFrequency", BD_PLAY_CHOREOGRAPHY_FREQUENCY);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:maxPlayDistance", BD_MAX_PLAY_DISTANCE);



        // Aggressive
        BD_AGGRO_HEALTH = registerInteger("betterdogs:bd_aggressive_health", BETTER_DOGS,
                (int) config.getAggressiveHealthBonus());
        BD_AGGRO_SPEED_PCT = registerInteger("betterdogs:bd_aggro_speed_percent", BETTER_DOGS,
                (int) (config.getAggressiveSpeedModifier() * 100));
        BD_AGGRO_DMG_PCT = registerInteger("betterdogs:bd_aggro_dmg_percent", BETTER_DOGS,
                (int) (config.getAggressiveDamageModifier() * 100));
        BD_AGGRO_FLEE_CHANCE = registerInteger("betterdogs:bd_aggro_flee_chance", BETTER_DOGS,
                config.getAggressiveFleeChance());
        // Pacifist
        BD_PACI_HEALTH = registerInteger("betterdogs:bd_paci_health", BETTER_DOGS,
                (int) config.getPacifistHealthBonus());
        BD_PACI_SPEED_PCT = registerInteger("betterdogs:bd_paci_speed_percent", BETTER_DOGS,
                (int) (config.getPacifistSpeedModifier() * 100));
        BD_PACI_DMG_PCT = registerInteger("betterdogs:bd_paci_dmg_percent", BETTER_DOGS,
                (int) (config.getPacifistDamageModifier() * 100));
        BD_PACI_KNOCKBACK_PCT = registerInteger("betterdogs:bd_paci_knockback_percent", BETTER_DOGS,
                (int) (config.getPacifistKnockbackModifier() * 100));
        BD_PACI_FLEE_CHANCE = registerInteger("betterdogs:bd_paci_flee_chance", BETTER_DOGS,
                config.getPacifistFleeChance());
        // Normal
        BD_NORMAL_HEALTH = registerInteger("betterdogs:bd_normal_health", BETTER_DOGS,
                (int) config.getNormalHealthBonus());
        BD_NORMAL_SPEED_PCT = registerInteger("betterdogs:bd_normal_speed_percent", BETTER_DOGS,
                (int) (config.getNormalSpeedModifier() * 100));
        BD_NORMAL_DMG_PCT = registerInteger("betterdogs:bd_normal_dmg_percent", BETTER_DOGS,
                (int) (config.getNormalDamageModifier() * 100));
        BD_NORMAL_FLEE_CHANCE = registerInteger("betterdogs:bd_normal_flee_chance", BETTER_DOGS,
                config.getNormalFleeChance());



        BD_AGGRO_FOLLOW_START = registerInteger("betterdogs:bd_aggro_follow_start", BETTER_DOGS,
                (int) config.getAggressiveFollowStart());
        BD_AGGRO_CHASE_DIST = registerInteger("betterdogs:bd_aggro_chase_dist", BETTER_DOGS,
                (int) config.getAggressiveChaseDistance());
        BD_AGGRO_DETECT_RANGE = registerInteger("betterdogs:bd_aggro_detect_range", BETTER_DOGS,
                (int) config.getAggressiveDetectionRange());
        BD_PACI_FOLLOW_START = registerInteger("betterdogs:bd_paci_follow_start", BETTER_DOGS,
                (int) config.getPacifistFollowStart());
        BD_NORMAL_FOLLOW_START = registerInteger("betterdogs:bd_normal_follow_start", BETTER_DOGS,
                (int) config.getNormalFollowStart());

        // Misc Social
        BD_BABY_MISCHIEF_PERMILLE = registerInteger("betterdogs:bd_baby_mischief_permille", BETTER_DOGS,
                (int) (config.getBabyMischiefChance() * 10));
        BD_HOWL_CHANCE = registerInteger("betterdogs:bd_howl_chance", BETTER_DOGS, 10);
        BD_PACK_SPREAD = registerInteger("betterdogs:bd_pack_spread", BETTER_DOGS, 20);
        BD_GIFT_FEED_THRESHOLD = registerInteger("betterdogs:bd_gift_feed_threshold", BETTER_DOGS, config.getGiftFeedThreshold());
        BD_GIFT_INTERACTION_COOLDOWN = registerInteger("betterdogs:bd_gift_interaction_cooldown", BETTER_DOGS, config.getGiftInteractionCooldown());
        BD_DEMERIT_ACCIDENTAL_ATTACKS = registerBoolean("betterdogs:bd_demerit_accidental_attacks", BETTER_DOGS, config.getDemeritAccidentalAttacks());

        // Discipline
        BD_BLOOD_FEUD_PERCENT = registerInteger("betterdogs:bd_blood_feud_percent", BETTER_DOGS,
                config.getBloodFeudChance());
        BD_BABY_RETALIATE_PERCENT = registerInteger("betterdogs:bd_baby_retaliate_percent", BETTER_DOGS,
                config.getBabyRetaliationChance());
        BD_WILD_HUNT_HEALTH_THRESHOLD = registerInteger("betterdogs:bd_wild_hunt_health_threshold", BETTER_DOGS, 50);



        BD_TERRITORIAL_RIVALRY = registerBoolean("betterdogs:bd_territorial_rivalry", BETTER_DOGS, true);
        // Territorial Matrix (v3.4.6)
        BD_TERR_AA_WAR = registerInteger("betterdogs:bd_territorial_matrix_aa_war", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixAAWar());
        BD_TERR_AA_MERGE = registerInteger("betterdogs:bd_territorial_matrix_aa_merge", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixAAMerge());
        BD_TERR_AN_WAR = registerInteger("betterdogs:bd_territorial_matrix_an_war", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixANWar());
        BD_TERR_AN_MERGE = registerInteger("betterdogs:bd_territorial_matrix_an_merge", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixANMerge());
        BD_TERR_AP_WAR = registerInteger("betterdogs:bd_territorial_matrix_ap_war", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixAPWar());
        BD_TERR_AP_MERGE = registerInteger("betterdogs:bd_territorial_matrix_ap_merge", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixAPMerge());
        BD_TERR_NN_WAR = registerInteger("betterdogs:bd_territorial_matrix_nn_war", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixNNWar());
        BD_TERR_NN_MERGE = registerInteger("betterdogs:bd_territorial_matrix_nn_merge", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixNNMerge());
        BD_TERR_NP_WAR = registerInteger("betterdogs:bd_territorial_matrix_np_war", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixNPWar());
        BD_TERR_NP_MERGE = registerInteger("betterdogs:bd_territorial_matrix_np_merge", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixNPMerge());
        BD_TERR_PP_WAR = registerInteger("betterdogs:bd_territorial_matrix_pp_war", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixPPWar());
        BD_TERR_PP_MERGE = registerInteger("betterdogs:bd_territorial_matrix_pp_merge", BETTER_DOGS,
                BetterDogsConfig.get().getTerrMatrixPPMerge());
        BD_TERRITORIAL_FATAL_CHANCE = registerInteger("betterdogs:bd_territorial_fatal_chance", BETTER_DOGS, 5);
        BD_TERRITORIAL_EXCLUSIVE_DISPUTES = registerBoolean("betterdogs:bd_territorial_exclusive_disputes",
                BETTER_DOGS, true);
        BD_WILD_PERSONALITY_BEHAVIOR = registerBoolean("betterdogs:bd_wild_personality_behavior",
                BETTER_DOGS, true);
        BD_TERRITORIAL_SEARCH_RADIUS = registerInteger("betterdogs:bd_territorial_search_radius", BETTER_DOGS,
                96);



        BD_DOG_GENETICS_ENABLED = registerBoolean("betterdogs:bd_dog_genetics_enabled", BETTER_DOGS, true);
        BD_MAX_SCALE_DEVIATION = DynamicGameRuleManager.integerRule("betterdogs:bd_max_scale_deviation", BETTER_DOGS, 30).range(0, 100).register();

        DynamicGameRuleManager.getDynamicRules().put("betterdogs:dogGeneticsEnabled", BD_DOG_GENETICS_ENABLED);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:maxScaleDeviation", BD_MAX_SCALE_DEVIATION);

        BD_BREED_SAME_CHANCE = registerInteger("betterdogs:bd_breed_same_chance", BETTER_DOGS,
                config.getBreedingSameParentChance());
        BD_BREED_SAME_OTHER_CHANCE = registerInteger("betterdogs:bd_breed_same_other_chance", BETTER_DOGS,
                config.getBreedingSameParentOtherChance());
        BD_BREED_MIXED_DOMINANT_CHANCE = registerInteger("betterdogs:bd_breed_mixed_dominant_chance",
                BETTER_DOGS, config.getBreedingMixedDominantChance());
        BD_BREED_MIXED_RECESSIVE_CHANCE = registerInteger("betterdogs:bd_breed_mixed_recessive_chance",
                BETTER_DOGS, config.getBreedingMixedRecessiveChance());
        BD_BREED_DILUTED_NORMAL_CHANCE = registerInteger("betterdogs:bd_breed_diluted_normal_chance",
                BETTER_DOGS, config.getBreedingDilutedNormalChance());
        BD_BREED_DILUTED_OTHER_CHANCE = registerInteger("betterdogs:bd_breed_diluted_other_chance",
                BETTER_DOGS, config.getBreedingDilutedOtherChance());
        // Litter Size (v3.4.0)
        BD_WOLF_LITTER_MAX_SIZE = registerInteger("betterdogs:bd_wolf_litter_max_size", BETTER_DOGS, 4);
        BD_WOLF_LITTER_EXTRA_CHANCE = registerInteger("betterdogs:bd_wolf_litter_extra_chance", BETTER_DOGS,
                20);



        BD_SPAWN_NORMAL_PERCENT = registerInteger("betterdogs:bd_spawn_normal_percent", BETTER_DOGS,
                config.spawnChanceNormal);
        BD_SPAWN_AGGRO_PERCENT = registerInteger("betterdogs:bd_spawn_aggro_percent", BETTER_DOGS,
                config.spawnChanceAggressive);
        BD_SPAWN_PACI_PERCENT = registerInteger("betterdogs:bd_spawn_paci_percent", BETTER_DOGS,
                config.spawnChancePacifist);
        BD_WOLF_PACK_CLUSTER_SIZE = registerInteger("betterdogs:bd_wolf_pack_cluster_size",
                BETTER_DOGS, 8);
        BD_WOLF_SPAWN_DENSITY_BOOST = registerInteger("betterdogs:bd_wolf_spawn_density_boost",
                BETTER_DOGS, 0);
        BD_WOLF_SPAWN_MULTIPLIER_PCT = registerInteger("betterdogs:bd_wolf_spawn_multiplier_percent",
                BETTER_DOGS, (int)(config.getWolfSpawnMultiplier() * 100));
        BD_WOLF_SPAWN_GROUP_MIN = registerInteger("betterdogs:bd_wolf_spawn_group_min",
                BETTER_DOGS, config.getSpawnGroupMin());
        BD_WOLF_SPAWN_GROUP_MAX = registerInteger("betterdogs:bd_wolf_spawn_group_max",
                BETTER_DOGS, config.getSpawnGroupMax());
        BD_WOLF_SPAWN_EXPANDED_BIOMES = registerBoolean("betterdogs:bd_wolf_spawn_expanded_biomes",
                BETTER_DOGS, config.getEnableExpandedBiomes());
        BD_DYNAMIC_CLIMATE_VARIANTS = registerBoolean("betterdogs:bd_dynamic_climate_variants",
                BETTER_DOGS, config.getEnableDynamicClimateVariants());

        // Guard Mode
        BD_PACIFIST_GUARD_BUFFS = registerBoolean("betterdogs:bd_pacifist_guard_buffs", BETTER_DOGS, config.getPacifistGuardBuffs());
        BD_ENABLE_INBRED_CURING = registerBoolean("betterdogs:bd_enable_inbred_curing", BETTER_DOGS, config.getEnableInbredCuring());
        BD_SHOW_RUNT_PARTICLES = registerBoolean("betterdogs:bd_show_runt_particles", BETTER_DOGS, config.getShowRuntParticles());
        BD_PARTICLE_DENSITY = registerInteger("betterdogs:bd_particle_density", BETTER_DOGS, config.getParticleDensityInt());
        BD_GUARD_PATROL_RANGE_AGGRESSIVE = registerInteger("betterdogs:bd_guard_patrol_range_aggressive", BETTER_DOGS, 12);
        BD_GUARD_PATROL_RANGE_NORMAL = registerInteger("betterdogs:bd_guard_patrol_range_normal", BETTER_DOGS, 0);
        BD_GUARD_PATROL_RANGE_PACIFIST = registerInteger("betterdogs:bd_guard_patrol_range_pacifist", BETTER_DOGS, 3);

        // Pack Spread Scaling
        BD_TAMED_PACK_SPREAD_MULTIPLIER = registerInteger("betterdogs:bd_tamed_pack_spread_multiplier", BETTER_DOGS,
                config.getTamedPackSpreadMultiplier());
        BD_TAMED_PACK_SPREAD_MAX = registerInteger("betterdogs:bd_tamed_pack_spread_max", BETTER_DOGS,
                config.getTamedPackSpreadMax());
        BD_WILD_PACK_SPREAD_MULTIPLIER = registerInteger("betterdogs:bd_wild_pack_spread_multiplier", BETTER_DOGS,
                config.getWildPackSpreadMultiplier());
        BD_WILD_PACK_SPREAD_MAX = registerInteger("betterdogs:bd_wild_pack_spread_max", BETTER_DOGS,
                config.getWildPackSpreadMax());

        BD_ALLOW_UNRESTRICTED_RIDING = registerBoolean("betterdogs:bd_allow_unrestricted_dog_riding", BETTER_DOGS, false);
        BD_ACTIONBAR_FEEDBACK = registerBoolean("betterdogs:bd_actionbar_feedback", BETTER_DOGS, false);

        BD_WOLF_MIN_SCALE_PERCENT = DynamicGameRuleManager.integerRule("betterdogs:bd_wolf_min_scale_percent", BETTER_DOGS,
                (int)(config.getWolfMinScale() * 100)).range(1, Integer.MAX_VALUE).register();
        BD_WOLF_MAX_SCALE_PERCENT = DynamicGameRuleManager.integerRule("betterdogs:bd_wolf_max_scale_percent", BETTER_DOGS,
                (int)(config.getWolfMaxScale() * 100)).range(1, Integer.MAX_VALUE).register();

        BD_ARCHETYPES_ENABLED = registerBoolean("betterdogs:bd_personality_archetypes_enabled", BETTER_DOGS, true);
        BD_ARCHETYPE_DISTRIBUTION_MODE = registerInteger("betterdogs:bd_personality_distribution_mode", BETTER_DOGS, 0, 0, 1);

        // Canine Explosive Reflex (BL-BD-006)
        BD_CANINE_EXPLOSIVE_REFLEX_ENABLED = registerBoolean("betterdogs:bd_canine_explosive_reflex_enabled", BETTER_DOGS, true);
        BD_HAZARD_FLEE_RADIUS = registerInteger("betterdogs:bd_hazard_flee_radius", BETTER_DOGS, 14, 4, 64);
        BD_FLEE_SPEED_MULTIPLIER = registerInteger("betterdogs:bd_flee_speed_multiplier", BETTER_DOGS, 170, 100, 300);

        DynamicGameRuleManager.getDynamicRules().put("betterdogs:canineExplosiveReflexEnabled", BD_CANINE_EXPLOSIVE_REFLEX_ENABLED);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:hazardFleeRadius", BD_HAZARD_FLEE_RADIUS);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:fleeSpeedMultiplier", BD_FLEE_SPEED_MULTIPLIER);

        // Ballistic Evasion Reflex (BL-BD-020)
        BD_BALLISTIC_EVASION_ENABLED = registerBoolean("betterdogs:bd_ballistic_evasion_enabled", BETTER_DOGS, true);
        BD_EVASION_REACTION_TICKS = registerInteger("betterdogs:bd_evasion_reaction_ticks", BETTER_DOGS, 20, 5, 60);
        BD_EVASION_LATERAL_IMPULSE = registerInteger("betterdogs:bd_evasion_lateral_impulse", BETTER_DOGS, 85, 20, 250);

        DynamicGameRuleManager.getDynamicRules().put("betterdogs:ballisticEvasionEnabled", BD_BALLISTIC_EVASION_ENABLED);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:evasionReactionTicks", BD_EVASION_REACTION_TICKS);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:evasionLateralImpulse", BD_EVASION_LATERAL_IMPULSE);

        // Ballistic Interceptor (BL-BD-021)
        BD_PROJECTILE_INTERCEPT = registerBoolean("betterdogs:bd_projectile_intercept", BETTER_DOGS, true);
        BD_INTERCEPTOR_OWNER_HEALTH_THRESHOLD = registerInteger("betterdogs:bd_interceptor_owner_health_threshold", BETTER_DOGS, 10, 0, 1000);

        DynamicGameRuleManager.getDynamicRules().put("betterdogs:projectileIntercept", BD_PROJECTILE_INTERCEPT);
        DynamicGameRuleManager.getDynamicRules().put("betterdogs:interceptorOwnerHealthThreshold", BD_INTERCEPTOR_OWNER_HEALTH_THRESHOLD);
    }

    // Internal Registration Helpers
    private static GameRule<Boolean> registerBoolean(String id, GameRuleCategory category, boolean defaultValue) {
        return DynamicGameRuleManager.booleanRule(id, category, defaultValue).register();
    }

    private static GameRule<Integer> registerInteger(String id, GameRuleCategory category, int defaultValue) {
        return DynamicGameRuleManager.integerRule(id, category, defaultValue).register();
    }

    private static GameRule<Integer> registerInteger(String id, GameRuleCategory category, int defaultValue, int min, int max) {
        return DynamicGameRuleManager.integerRule(id, category, defaultValue).range(min, max).register();
    }

    // Static Null-Safe Accessors
    public static boolean getBoolean(net.minecraft.world.level.Level level, GameRule<Boolean> rule, boolean fallback) {
        if (level == null || rule == null) {
            return fallback;
        }
        try {
            if (level instanceof net.minecraft.server.level.ServerLevel serverLevel) {
                net.minecraft.world.level.gamerules.GameRules rules = serverLevel.getGameRules();
                if (rules != null) {
                    Boolean value = rules.get(rule);
                    return value != null ? value : fallback;
                }
                return fallback;
            }
            return DynamicGameRuleManager.getBoolean(level, rule);
        } catch (Throwable t) {
            return fallback;
        }
    }

    public static boolean isHooverQuirkEnabled(net.minecraft.world.level.Level level) {
        return getBoolean(level, BD_HOOVER_QUIRK_ENABLED, true);
    }

    public static int getInt(net.minecraft.world.level.Level level, GameRule<Integer> rule, int fallback) {
        if (level == null || rule == null) {
            return fallback;
        }
        try {
            if (level instanceof net.minecraft.server.level.ServerLevel serverLevel) {
                net.minecraft.world.level.gamerules.GameRules rules = serverLevel.getGameRules();
                if (rules != null) {
                    Integer value = rules.get(rule);
                    return value != null ? value : fallback;
                }
                return fallback;
            }
            return DynamicGameRuleManager.getInt(level, rule);
        } catch (Throwable t) {
            return fallback;
        }
    }

    public static boolean isHornCommandsEnabled(net.minecraft.world.level.Level level) {
        return getBoolean(level, BD_HORN_COMMANDS_ENABLED, true);
    }

    public static boolean isFetchEnabled(net.minecraft.world.level.Level level) {
        return getBoolean(level, BD_FETCH_ENABLED, true);
    }

    public static int getFetchRange(net.minecraft.world.level.Level level) {
        return getInt(level, BD_FETCH_RANGE, 16);
    }

    public static boolean isZoomiesEnabled(net.minecraft.world.level.Level level) {
        return getBoolean(level, BD_ZOOMIES_ENABLED, true);
    }

    public static int getZoomiesDurationTicks(net.minecraft.world.level.Level level) {
        return getInt(level, BD_ZOOMIES_DURATION_TICKS, 160);
    }

    public static boolean isDogPlayFightingEnabled(net.minecraft.world.level.Level level) {
        return getBoolean(level, BD_DOG_PLAY_FIGHTING, true);
    }

    public static int getPlayFightFrequency(Level level) {
        return getInt(level, BD_DOG_PLAY_FIGHT_FREQUENCY, BetterDogsConfig.get() != null ? BetterDogsConfig.get().getPlayFightFrequency() : 400);
    }

    public static int getPlayFightChance(Level level) {
        return getInt(level, BD_DOG_PLAY_FIGHT_CHANCE, BetterDogsConfig.get() != null ? BetterDogsConfig.get().getPlayFightChance() : 100);
    }

    public static int getPlayPenaltyMinutes(net.minecraft.world.level.Level level) {
        return getInt(level, BD_PLAY_PENALTY_MINUTES, 10);
    }

    public static boolean isDogPlayChoreographyEnabled(Level level) {
        return getBoolean(level, BD_DOG_PLAY_CHOREOGRAPHY_ENABLED, true);
    }

    public static int getPlayChoreographyFrequency(Level level) {
        return getInt(level, BD_PLAY_CHOREOGRAPHY_FREQUENCY, 2400);
    }

    public static int getMaxPlayDistance(Level level) {
        return getInt(level, BD_MAX_PLAY_DISTANCE, 16);
    }

    public static boolean isDogGeneticsEnabled(Level level) {
        return getBoolean(level, BD_DOG_GENETICS_ENABLED, true);
    }

    public static int getMaxScaleDeviation(Level level) {
        return getInt(level, BD_MAX_SCALE_DEVIATION, 30);
    }

    public static boolean isArchetypesEnabled(Level level) {
        return getBoolean(level, BD_ARCHETYPES_ENABLED, true);
    }

    public static boolean isCanineExplosiveReflexEnabled(Level level) {
        return getBoolean(level, BD_CANINE_EXPLOSIVE_REFLEX_ENABLED, true);
    }

    public static int getHazardFleeRadius(Level level) {
        return getInt(level, BD_HAZARD_FLEE_RADIUS, 14);
    }

    public static int getFleeSpeedMultiplier(Level level) {
        return getInt(level, BD_FLEE_SPEED_MULTIPLIER, 170);
    }

    public static boolean isBallisticEvasionEnabled(Level level) {
        return getBoolean(level, BD_BALLISTIC_EVASION_ENABLED, true);
    }

    public static int getEvasionReactionTicks(Level level) {
        return getInt(level, BD_EVASION_REACTION_TICKS, 20);
    }

    public static int getEvasionLateralImpulse(Level level) {
        return getInt(level, BD_EVASION_LATERAL_IMPULSE, 85);
    }

    public static int getArchetypeDistributionMode(Level level) {
        return getInt(level, BD_ARCHETYPE_DISTRIBUTION_MODE, 0);
    }

    public static boolean isProjectileInterceptEnabled(Level level) {
        return getBoolean(level, BD_PROJECTILE_INTERCEPT, true);
    }

    public static int getInterceptorOwnerHealthThreshold(Level level) {
        return getInt(level, BD_INTERCEPTOR_OWNER_HEALTH_THRESHOLD, 10);
    }
}
