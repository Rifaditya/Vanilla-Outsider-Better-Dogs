// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.vanillaoutsider.betterdogs;

import java.lang.reflect.Field;
import java.util.UUID;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.entity.animal.Wolf;
import net.vanillaoutsider.betterdogs.util.WolfDispositionHelper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sun.misc.Unsafe;

public class WolfDispositionTest {

    private static final Unsafe UNSAFE = initUnsafe();

    private static Unsafe initUnsafe() {
        try {
            Field f = Unsafe.class.getDeclaredField("theUnsafe");
            f.setAccessible(true);
            return (Unsafe) f.get(null);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize Unsafe", e);
        }
    }

    @BeforeAll
    static void bootstrapMinecraft() {
        try {
            SharedConstants.tryDetectVersion();
            Bootstrap.bootStrap();
        } catch (Throwable ignored) {
        }
    }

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
        Assertions.assertFalse(WolfDispositionHelper.isPlayful((net.minecraft.world.entity.animal.Wolf) null));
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
    @DisplayName("Verify Hoover Quirk Rare Weighted Distribution (10,000 UUIDs) and Tamed-Only Gate")
    public void testHooverDistributionAndTamedGate() throws Exception {
        Assertions.assertFalse(WolfDispositionHelper.isHooverScavenger((UUID) null, WolfPersonality.AGGRESSIVE));

        int trials = 10000;
        int hooverCount = 0;
        for (int i = 0; i < trials; i++) {
            UUID id = new UUID(0x10000000L + i, 0x9E3779B97F4A7C15L * (i + 1L));
            int mod = i % 5;
            // 60% Normal (0,1,2), 20% Aggressive (3), 20% Pacifist (4)
            WolfPersonality personality = mod == 3 ? WolfPersonality.AGGRESSIVE
                    : (mod == 4 ? WolfPersonality.PACIFIST : WolfPersonality.NORMAL);

            int chance = WolfDispositionHelper.getHooverChance(id, personality);
            switch (personality) {
                case AGGRESSIVE -> Assertions.assertTrue(chance >= 10 && chance <= 30,
                        "Aggressive hoover chance must be in [10, 30], got " + chance);
                case NORMAL -> Assertions.assertTrue(chance >= 2 && chance <= 22,
                        "Normal hoover chance must be in [2, 22], got " + chance);
                case PACIFIST -> Assertions.assertTrue(chance >= 0 && chance <= 15,
                        "Pacifist hoover chance must be in [0, 15], got " + chance);
            }

            if (WolfDispositionHelper.isHooverScavenger(id, personality)) {
                hooverCount++;
            }
        }

        double rate = (double) hooverCount / trials;
        Assertions.assertTrue(rate >= 0.08 && rate <= 0.17,
                "Weighted Hoover population rate must fall in [0.08, 0.17], observed: " + rate);

        // Locate deterministic UUID that rolls true for NORMAL Hoover
        UUID hooverUuid = null;
        for (long i = 1; i < 10000; i++) {
            UUID candidate = new UUID(0L, i);
            if (WolfDispositionHelper.isHooverScavenger(candidate, WolfPersonality.NORMAL)) {
                hooverUuid = candidate;
                break;
            }
        }
        Assertions.assertNotNull(hooverUuid, "Expected to find a NORMAL Hoover UUID within 10,000 candidates");

        StubHooverWolf wolf = (StubHooverWolf) UNSAFE.allocateInstance(StubHooverWolf.class);
        wolf.uuid = hooverUuid;
        wolf.tame = false;
        Assertions.assertFalse(WolfDispositionHelper.isHooverScavenger(wolf),
                "Wild wolf must never qualify as Hoover scavenger even with Hoover UUID");

        wolf.tame = true;
        Assertions.assertTrue(WolfDispositionHelper.isHooverScavenger(wolf),
                "Tamed dog with Hoover UUID must qualify as Hoover scavenger");
    }

    private static final class StubHooverWolf extends Wolf {
        UUID uuid;
        boolean tame;

        private StubHooverWolf() {
            super(null, null);
        }

        @Override
        public UUID getUUID() {
            return this.uuid;
        }

        @Override
        public boolean isTame() {
            return this.tame;
        }
    }
}

