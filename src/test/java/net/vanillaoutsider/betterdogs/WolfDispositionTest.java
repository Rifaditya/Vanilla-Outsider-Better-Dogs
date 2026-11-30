// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.vanillaoutsider.betterdogs;

import java.lang.reflect.Field;
import java.util.UUID;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.vanillaoutsider.betterdogs.util.WolfDispositionHelper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sun.misc.Unsafe;

public class WolfDispositionTest {

    @Test
    @DisplayName("Verify Deterministic Seed Calculation for Wolf Disposition")
    public void testDispositionDeterminism() {
        UUID testUuid = UUID.fromString("98765432-4321-4321-4321-cba987654321");
        int roll1 = WolfDispositionHelper.getSeededRoll(testUuid, WolfDispositionHelper.SALT_FETCH);
        int roll2 = WolfDispositionHelper.getSeededRoll(testUuid, WolfDispositionHelper.SALT_FETCH);

        Assertions.assertEquals(roll1, roll2, "Same UUID must always produce identical roll.");
        Assertions.assertTrue(roll1 >= 0 && roll1 < 100, "Roll must be in [0, 99].");
    }

    @Test
    @DisplayName("Verify Full-Spectrum Offset Bounds and Clamping Across Personalities")
    public void testFullSpectrumPersonalityRanges() {
        for (int i = 0; i < 100; i++) {
            UUID randomUuid = UUID.randomUUID();

            int offsetFetch = WolfDispositionHelper.getSeededOffset(randomUuid, WolfDispositionHelper.SALT_FETCH, -100, 100);
            Assertions.assertTrue(offsetFetch >= -100 && offsetFetch <= 100, "Fetch offset must be in [-100, 100]");

            int aggroFetch = WolfDispositionHelper.getFetchReluctanceChance(randomUuid, WolfPersonality.AGGRESSIVE);
            int normalFetch = WolfDispositionHelper.getFetchReluctanceChance(randomUuid, WolfPersonality.NORMAL);
            int paciFetch = WolfDispositionHelper.getFetchReluctanceChance(randomUuid, WolfPersonality.PACIFIST);

            Assertions.assertTrue(aggroFetch >= 0 && aggroFetch <= 100, "Aggressive fetch reluctance must clamp in [0, 100]");
            Assertions.assertTrue(normalFetch >= 0 && normalFetch <= 100, "Normal fetch reluctance must clamp in [0, 100]");
            Assertions.assertTrue(paciFetch >= 0 && paciFetch <= 100, "Pacifist fetch reluctance must clamp in [0, 100]");

            int aggroStorm = WolfDispositionHelper.getStormFearlessChance(randomUuid, WolfPersonality.AGGRESSIVE);
            int normalStorm = WolfDispositionHelper.getStormFearlessChance(randomUuid, WolfPersonality.NORMAL);
            int paciStorm = WolfDispositionHelper.getStormFearlessChance(randomUuid, WolfPersonality.PACIFIST);

            Assertions.assertTrue(aggroStorm >= 0 && aggroStorm <= 100, "Aggressive storm fearlessness must clamp in [0, 100]");
            Assertions.assertTrue(normalStorm >= 0 && normalStorm <= 100, "Normal storm fearlessness must clamp in [0, 100]");
            Assertions.assertTrue(paciStorm >= 0 && paciStorm <= 100, "Pacifist storm fearlessness must clamp in [0, 100]");

            int aggroHowl = WolfDispositionHelper.getQuietHowlerChance(randomUuid, WolfPersonality.AGGRESSIVE);
            int normalHowl = WolfDispositionHelper.getQuietHowlerChance(randomUuid, WolfPersonality.NORMAL);
            int paciHowl = WolfDispositionHelper.getQuietHowlerChance(randomUuid, WolfPersonality.PACIFIST);

            Assertions.assertTrue(aggroHowl >= 0 && aggroHowl <= 100, "Aggressive quietness must clamp in [0, 100]");
            Assertions.assertTrue(normalHowl >= 0 && normalHowl <= 100, "Normal quietness must clamp in [0, 100]");
            Assertions.assertTrue(paciHowl >= 0 && paciHowl <= 100, "Pacifist quietness must clamp in [0, 100]");

            int aggroHoover = WolfDispositionHelper.getHooverChance(randomUuid, WolfPersonality.AGGRESSIVE);
            int normalHoover = WolfDispositionHelper.getHooverChance(randomUuid, WolfPersonality.NORMAL);
            int paciHoover = WolfDispositionHelper.getHooverChance(randomUuid, WolfPersonality.PACIFIST);

            Assertions.assertTrue(aggroHoover >= 0 && aggroHoover <= 100, "Aggressive hoover must clamp in [0, 100]");
            Assertions.assertTrue(normalHoover >= 0 && normalHoover <= 100, "Normal hoover must clamp in [0, 100]");
            Assertions.assertTrue(paciHoover >= 0 && paciHoover <= 100, "Pacifist hoover must clamp in [0, 100]");
        }
    }

    @Test
    @DisplayName("Verify Null Safety and Default Safe Fallbacks")
    public void testNullSafety() {
        Assertions.assertEquals(50, WolfDispositionHelper.getSeededRoll(null, 0L));
        Assertions.assertEquals(0, WolfDispositionHelper.getSeededOffset(null, 0L, -100, 100));
        Assertions.assertTrue(WolfDispositionHelper.shouldFetch(null));
        Assertions.assertFalse(WolfDispositionHelper.shouldHeadTiltOnIgnoredStick(null));
        Assertions.assertFalse(WolfDispositionHelper.isStormFearless(null));
        Assertions.assertFalse(WolfDispositionHelper.isQuietHowler(null));
        Assertions.assertFalse(WolfDispositionHelper.isHooverScavenger(null));
        Assertions.assertFalse(WolfDispositionHelper.isPlayful((net.minecraft.world.entity.animal.wolf.Wolf) null));
        Assertions.assertFalse(WolfDispositionHelper.isPlayful((UUID) null));
        Assertions.assertTrue(WolfDispositionHelper.isPlayful((UUID) null, true));
    }

    @Test
    @DisplayName("Verify Playful Personality Trait Determinism and Puppy Trait")
    public void testPlayfulTrait() {
        UUID fixedUuid = UUID.fromString("01234567-89ab-cdef-0123-456789abcdef");
        boolean playful1 = WolfDispositionHelper.isPlayful(fixedUuid, false);
        boolean playful2 = WolfDispositionHelper.isPlayful(fixedUuid, false);
        Assertions.assertEquals(playful1, playful2, "Same UUID must always yield identical playful trait roll.");

        Assertions.assertTrue(WolfDispositionHelper.isPlayful(fixedUuid, true), "Puppies must always be playful.");

        int playfulCount = 0;
        int trials = 1000;
        for (int i = 0; i < trials; i++) {
            UUID id = UUID.randomUUID();
            Assertions.assertTrue(WolfDispositionHelper.isPlayful(id, true), "Puppy must always be playful.");
            if (WolfDispositionHelper.isPlayful(id, false)) {
                playfulCount++;
            }
        }
        Assertions.assertTrue(playfulCount >= 330 && playfulCount <= 470,
                "Adult playful trait roll should center around 40% (observed: " + playfulCount + "/" + trials + ")");
    }

    @Test
    @DisplayName("BL-BD-072: Verify weighted 10,000-UUID Hoover rate (~12.3%) and per-personality bounds")
    public void testHooverWeightedPopulationDistributionAndBounds() {
        int trials = 10_000;
        int hooverCount = 0;

        for (int i = 0; i < trials; i++) {
            UUID id = new UUID(0x9E3779B97F4A7C15L * (i + 1L), i * 0xBF58476D1CE4E5B9L);
            int mod = i % 5;
            WolfPersonality personality = switch (mod) {
                case 0 -> WolfPersonality.AGGRESSIVE; // 20%
                case 1 -> WolfPersonality.PACIFIST;   // 20%
                default -> WolfPersonality.NORMAL;    // 60%
            };

            int aggroChance = WolfDispositionHelper.getHooverChance(id, WolfPersonality.AGGRESSIVE);
            int normalChance = WolfDispositionHelper.getHooverChance(id, WolfPersonality.NORMAL);
            int pacifistChance = WolfDispositionHelper.getHooverChance(id, WolfPersonality.PACIFIST);

            Assertions.assertTrue(aggroChance >= 10 && aggroChance <= 30,
                    "AGGRESSIVE Hoover chance must stay in [10, 30], got " + aggroChance);
            Assertions.assertTrue(normalChance >= 2 && normalChance <= 22,
                    "NORMAL Hoover chance must stay in [2, 22], got " + normalChance);
            Assertions.assertTrue(pacifistChance >= 0 && pacifistChance <= 15,
                    "PACIFIST Hoover chance must stay in [0, 15], got " + pacifistChance);

            if (WolfDispositionHelper.isHooverScavenger(id, personality)) {
                hooverCount++;
            }
        }

        double overallRate = (double) hooverCount / trials;
        Assertions.assertTrue(overallRate >= 0.08 && overallRate <= 0.17,
                "Weighted Hoover population incidence must be in [0.08, 0.17] (~12.3%), observed: " + overallRate);
    }

    @Test
    @DisplayName("BL-BD-072: Verify isHooverScavenger(Wolf) rejects wild wolves and accepts eligible tamed dogs")
    public void testHooverTamedOnlyGateWithUnsafeWolfStub() throws Exception {
        UUID hooverUuid = null;
        for (int i = 0; i < 10_000; i++) {
            UUID candidate = new UUID(0x123456789ABCDEF0L + i, 0x0FEDCBA987654321L ^ (i * 31L));
            if (WolfDispositionHelper.isHooverScavenger(candidate, WolfPersonality.AGGRESSIVE)) {
                hooverUuid = candidate;
                break;
            }
        }
        Assertions.assertNotNull(hooverUuid, "Expected a deterministic Hoover-positive UUID");

        Field theUnsafe = Unsafe.class.getDeclaredField("theUnsafe");
        theUnsafe.setAccessible(true);
        Unsafe unsafe = (Unsafe) theUnsafe.get(null);

        HooverStubWolf wildWolf = (HooverStubWolf) unsafe.allocateInstance(HooverStubWolf.class);
        wildWolf.init(hooverUuid, false, WolfPersonality.AGGRESSIVE);
        Assertions.assertFalse(WolfDispositionHelper.isHooverScavenger(wildWolf),
                "Wild wolf must never qualify as Hoover scavenger even with Hoover-positive UUID");

        HooverStubWolf tamedWolf = (HooverStubWolf) unsafe.allocateInstance(HooverStubWolf.class);
        tamedWolf.init(hooverUuid, true, WolfPersonality.AGGRESSIVE);
        Assertions.assertTrue(WolfDispositionHelper.isHooverScavenger(tamedWolf),
                "Tamed dog with Hoover-positive UUID must qualify as Hoover scavenger");
    }

    private static final class HooverStubWolf extends Wolf implements WolfExtensions {
        private UUID uuid;
        private boolean tame;
        private WolfPersonality personality;

        private HooverStubWolf() {
            super(null, null);
        }

        void init(UUID uuid, boolean tame, WolfPersonality personality) {
            this.uuid = uuid;
            this.tame = tame;
            this.personality = personality;
        }

        @Override public UUID getUUID() { return this.uuid; }
        @Override public boolean isTame() { return this.tame; }
        @Override public WolfPersonality betterdogs$getPersonality() { return this.personality; }
        @Override public void betterdogs$setPersonality(WolfPersonality personality) { this.personality = personality; }
        @Override public boolean betterdogs$hasPersonality() { return this.personality != null; }
        @Override public int betterdogs$getLastDamageTime() { return 0; }
        @Override public void betterdogs$setLastDamageTime(int time) {}
        @Override public boolean betterdogs$isSubmissive() { return false; }
        @Override public void betterdogs$setSubmissive(boolean submissive) {}
        @Override public String betterdogs$getBloodFeudTarget() { return ""; }
        @Override public void betterdogs$setBloodFeudTarget(String targetUuid) {}
        @Override public boolean betterdogs$hasBloodFeud() { return false; }
        @Override public long betterdogs$getLastMischiefDay() { return 0L; }
        @Override public void betterdogs$setLastMischiefDay(long day) {}
        @Override public boolean betterdogs$isBeingDisciplined() { return false; }
        @Override public void betterdogs$setBeingDisciplined(boolean isBeingDisciplined) {}
        @Override public void betterdogs$setSocialState(net.minecraft.world.entity.LivingEntity target, SocialAction action, int maxDurationTicks) {}
        @Override public net.minecraft.world.entity.LivingEntity betterdogs$getSocialTarget() { return null; }
        @Override public SocialAction betterdogs$getSocialAction() { return SocialAction.NONE; }
        @Override public boolean betterdogs$isSocialModeActive() { return false; }
        @Override public void betterdogs$tickSocialMode() {}
        @Override public long betterdogs$getDNA() { return 0L; }
        @Override public void betterdogs$setDNA(long dna) {}
        @Override public float betterdogs$getSocialScale() { return 1.0f; }
        @Override public void betterdogs$setSocialScale(float scale) {}
        @Override public net.dasik.social.core.EntitySocialScheduler betterdogs$getScheduler() { return null; }
        @Override public net.dasik.social.core.EntitySocialScheduler betterdogs$getOrInitializeScheduler() { return null; }
        @Override public void betterdogs$tickScheduler() {}
        @Override public int betterdogs$getAffinity(String targetUuid) { return 0; }
        @Override public void betterdogs$adjustAffinity(String targetUuid, int delta) {}
        @Override public UUID betterdogs$getLeaderUuid() { return null; }
        @Override public void betterdogs$setLeaderUuid(UUID uuid) {}
        @Override public boolean betterdogs$isGuardMode() { return false; }
        @Override public void betterdogs$setGuardMode(boolean guardMode) {}
        @Override public net.minecraft.core.BlockPos betterdogs$getGuardPos() { return null; }
        @Override public void betterdogs$setGuardPos(net.minecraft.core.BlockPos pos) {}
        @Override public boolean betterdogs$isSittingManually() { return false; }
        @Override public void betterdogs$setSittingManually(boolean sitting) {}
        @Override public boolean betterdogs$isAdoptable() { return false; }
        @Override public void betterdogs$setAdoptable(boolean adoptable) {}
        @Override public float betterdogs$getHealthBonus() { return 0.0f; }
        @Override public void betterdogs$setHealthBonus(float hp) {}
        @Override public float betterdogs$getDamageMod() { return 0.0f; }
        @Override public void betterdogs$setDamageMod(float dmg) {}
        @Override public float betterdogs$getSpeedMod() { return 0.0f; }
        @Override public void betterdogs$setSpeedMod(float speed) {}
        @Override public boolean betterdogs$areStatsRolled() { return false; }
        @Override public void betterdogs$setStatsRolled(boolean rolled) {}
        @Override public int betterdogs$getPushWaitTimer() { return 0; }
        @Override public void betterdogs$setPushWaitTimer(int ticks) {}
        @Override public net.minecraft.core.BlockPos betterdogs$getPathfindAvoidPos() { return null; }
        @Override public void betterdogs$setPathfindAvoidPos(net.minecraft.core.BlockPos pos) {}
        @Override public net.minecraft.world.entity.ai.goal.GoalSelector betterdogs$getGoalSelector() { return null; }
        @Override public long betterdogs$getSoothedTime() { return 0L; }
        @Override public void betterdogs$setSoothedTime(long time) {}
        @Override public net.minecraft.core.BlockPos betterdogs$getSoundLocationTarget() { return null; }
        @Override public void betterdogs$setSoundLocationTarget(net.minecraft.core.BlockPos pos) {}
        @Override public int betterdogs$getPassiveOverrideTicks() { return 0; }
        @Override public void betterdogs$setPassiveOverrideTicks(int ticks) {}
        @Override public String betterdogs$getNemesisEntityType() { return ""; }
        @Override public void betterdogs$setNemesisEntityType(String type) {}
        @Override public long betterdogs$getNemesisExpiryTime() { return 0L; }
        @Override public void betterdogs$setNemesisExpiryTime(long time) {}
        @Override public boolean betterdogs$hasFetchedItem() { return false; }
        @Override public void betterdogs$setHasFetchedItem(boolean fetched) {}
        @Override public net.minecraft.world.item.ItemStack betterdogs$getFetchedItemStack() { return null; }
        @Override public void betterdogs$setFetchedItemStack(net.minecraft.world.item.ItemStack stack) {}
        @Override public int betterdogs$getZoomiesTicks() { return 0; }
        @Override public void betterdogs$setZoomiesTicks(int ticks) {}
        @Override public int betterdogs$getHowlingTicks() { return 0; }
        @Override public void betterdogs$setHowlingTicks(int ticks) {}
    }
}
