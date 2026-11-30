// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.vanillaoutsider.betterdogs;

import java.lang.reflect.Field;
import java.util.UUID;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.vanillaoutsider.betterdogs.personality.CanineArchetype;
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
        Assertions.assertFalse(WolfDispositionHelper.isHooverScavenger(null));
        Assertions.assertFalse(WolfDispositionHelper.isPlayful((net.minecraft.world.entity.animal.wolf.Wolf) null));
        Assertions.assertFalse(WolfDispositionHelper.isPlayful((UUID) null));
        Assertions.assertTrue(WolfDispositionHelper.isPlayful((UUID) null, true));
    }

    @Test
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
    @DisplayName("Verify 10,000-UUID Hoover Weighted Population Rate [8%, 17%] and Calibrated Bounds")
    public void testHooverWeightedPopulationDistributionAndBounds() {
        int trials = 10000;
        int hooverCount = 0;

        for (int i = 0; i < trials; i++) {
            UUID id = UUID.randomUUID();
            int aggroChance = WolfDispositionHelper.getHooverChance(id, WolfPersonality.AGGRESSIVE);
            int normalChance = WolfDispositionHelper.getHooverChance(id, WolfPersonality.NORMAL);
            int paciChance = WolfDispositionHelper.getHooverChance(id, WolfPersonality.PACIFIST);

            Assertions.assertTrue(aggroChance >= 10 && aggroChance <= 30,
                    "Aggressive Hoover chance must stay within [10, 30], got " + aggroChance);
            Assertions.assertTrue(normalChance >= 2 && normalChance <= 22,
                    "Normal Hoover chance must stay within [2, 22], got " + normalChance);
            Assertions.assertTrue(paciChance >= 0 && paciChance <= 15,
                    "Pacifist Hoover chance must stay within [0, 15], got " + paciChance);

            // Spawn weights: 60% Normal, 20% Aggressive, 20% Pacifist
            int bucket = i % 10;
            WolfPersonality personality = (bucket < 6)
                    ? WolfPersonality.NORMAL
                    : (bucket < 8 ? WolfPersonality.AGGRESSIVE : WolfPersonality.PACIFIST);

            if (WolfDispositionHelper.isHooverScavenger(id, personality)) {
                hooverCount++;
            }
        }

        double rate = (double) hooverCount / (double) trials;
        Assertions.assertTrue(rate >= 0.08 && rate <= 0.17,
                "Weighted Hoover population rate must fall within [0.08, 0.17], observed=" + rate);
    }

    @Test
    @DisplayName("Verify Hoover Quirk Requires Tamed Wolf (Wild Wolves Always Excluded)")
    public void testHooverWildVsTamedGateWithUnsafeStub() throws Exception {
        Assertions.assertFalse(WolfDispositionHelper.isHooverScavenger((UUID) null, WolfPersonality.AGGRESSIVE));

        UUID hooverUuid = null;
        for (int i = 0; i < 1000; i++) {
            UUID candidate = UUID.randomUUID();
            if (WolfDispositionHelper.isHooverScavenger(candidate, WolfPersonality.AGGRESSIVE)) {
                hooverUuid = candidate;
                break;
            }
        }
        Assertions.assertNotNull(hooverUuid, "Expected to find at least one Hoover-qualifying UUID within 1000 rolls");

        Field theUnsafe = Unsafe.class.getDeclaredField("theUnsafe");
        theUnsafe.setAccessible(true);
        Unsafe unsafe = (Unsafe) theUnsafe.get(null);

        HooverStubWolf wildWolf = (HooverStubWolf) unsafe.allocateInstance(HooverStubWolf.class);
        wildWolf.init(hooverUuid, false, WolfPersonality.AGGRESSIVE);
        Assertions.assertFalse(WolfDispositionHelper.isHooverScavenger(wildWolf),
                "Wild wolf must never qualify as Hoover scavenger even with Hoover UUID");

        HooverStubWolf tamedWolf = (HooverStubWolf) unsafe.allocateInstance(HooverStubWolf.class);
        tamedWolf.init(hooverUuid, true, WolfPersonality.AGGRESSIVE);
        Assertions.assertTrue(WolfDispositionHelper.isHooverScavenger(tamedWolf),
                "Tamed wolf with Hoover UUID must qualify as Hoover scavenger");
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
        @Override public void betterdogs$setPersonality(WolfPersonality p) { this.personality = p; }
        @Override public boolean betterdogs$hasPersonality() { return this.personality != null; }
        @Override public CanineArchetype betterdogs$getCanineArchetype() { return CanineArchetype.GUARDIAN; }
        @Override public float betterdogs$getSocialScale() { return 1.0f; }
        @Override public void betterdogs$setSocialScale(float scale) {}
        @Override public long betterdogs$getDnaSeed() { return 0L; }
        @Override public String betterdogs$getFavoriteTreat() { return ""; }
        @Override public void betterdogs$setFavoriteTreat(String treat) {}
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
        @Override public void betterdogs$setCollarColor(net.minecraft.world.item.DyeColor color) {}
        @Override public UUID betterdogs$getParentUUID1() { return null; }
        @Override public void betterdogs$setParentUUID1(UUID uuid) {}
        @Override public UUID betterdogs$getParentUUID2() { return null; }
        @Override public void betterdogs$setParentUUID2(UUID uuid) {}
        @Override public boolean betterdogs$isInbred() { return false; }
        @Override public void betterdogs$setInbred(boolean inbred) {}
        @Override public boolean betterdogs$isGuarding() { return false; }
        @Override public void betterdogs$setGuarding(boolean guarding) {}
        @Override public net.minecraft.core.BlockPos betterdogs$getGuardPos() { return null; }
        @Override public void betterdogs$setGuardPos(net.minecraft.core.BlockPos pos) {}
        @Override public boolean betterdogs$isUpForAdoption() { return false; }
        @Override public void betterdogs$setUpForAdoption(boolean adoption) {}
        @Override public long betterdogs$getLastGiftDay() { return -1L; }
        @Override public void betterdogs$setLastGiftDay(long day) {}
        @Override public int betterdogs$getZoomiesTicks() { return 0; }
        @Override public void betterdogs$setZoomiesTicks(int ticks) {}
        @Override public boolean betterdogs$hasFetchedStick() { return false; }
        @Override public void betterdogs$setHasFetchedStick(boolean fetched) {}
        @Override public int betterdogs$getCalmTicks() { return 0; }
        @Override public void betterdogs$setCalmTicks(int ticks) {}
        @Override public int betterdogs$getHowlingTicks() { return 0; }
        @Override public void betterdogs$setHowlingTicks(int ticks) {}
        @Override public net.minecraft.core.Holder<net.minecraft.world.entity.animal.wolf.WolfVariant> betterdogs$getVariant() { return null; }
        @Override public void betterdogs$setVariant(net.minecraft.core.Holder<net.minecraft.world.entity.animal.wolf.WolfVariant> variant) {}
        @Override public net.minecraft.core.Holder<net.minecraft.world.entity.animal.wolf.WolfSoundVariant> betterdogs$getSoundVariant() { return null; }
        @Override public int betterdogs$getFeedCount() { return 0; }
        @Override public void betterdogs$setFeedCount(int count) {}
        @Override public net.minecraft.world.entity.LivingEntity betterdogs$getRetaliationTarget() { return null; }
        @Override public void betterdogs$setRetaliationTarget(net.minecraft.world.entity.LivingEntity target, int ticks) {}
        @Override public int betterdogs$getRetaliationTicks() { return 0; }
        @Override public String betterdogs$getBloodFeudTarget() { return ""; }
        @Override public void betterdogs$setBloodFeudTarget(String targetUuid) {}
        @Override public boolean betterdogs$hasBloodFeud() { return false; }
        @Override public int betterdogs$getPlayFightCooldown() { return 0; }
        @Override public void betterdogs$setPlayFightCooldown(int ticks) {}
        @Override public UUID betterdogs$getLeaderUUID() { return null; }
        @Override public void betterdogs$setLeaderUUID(UUID uuid) {}
        @Override public boolean betterdogs$isPackLeader() { return false; }
        @Override public void betterdogs$setPackLeader(boolean isLeader) {}
        @Override public int betterdogs$getWanderlustTicks() { return 0; }
        @Override public void betterdogs$setWanderlustTicks(int ticks) {}
    }
}
