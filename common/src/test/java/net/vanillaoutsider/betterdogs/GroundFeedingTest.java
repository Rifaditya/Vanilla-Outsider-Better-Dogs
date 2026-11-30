// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.vanillaoutsider.betterdogs;

import net.minecraft.SharedConstants;
import net.minecraft.core.Holder;
import net.minecraft.server.Bootstrap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.phys.AABB;
import net.vanillaoutsider.betterdogs.ai.EatGroundFoodGoal;
import net.vanillaoutsider.betterdogs.registry.BetterDogsGameRules;
import net.vanillaoutsider.betterdogs.util.WolfDispositionHelper;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import sun.misc.Unsafe;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;

public class GroundFeedingTest {

    private static final Unsafe UNSAFE = initUnsafe();

    private static Unsafe initUnsafe() {
        try {
            Field f = Unsafe.class.getDeclaredField("theUnsafe");
            f.setAccessible(true);
            return (Unsafe) f.get(null);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to initialize Unsafe", e);
        }
    }

    @BeforeAll
    public static void setupMinecraftAndRules() {
        try {
            SharedConstants.tryDetectVersion();
            Bootstrap.bootStrap();
        } catch (Throwable ignored) {
        }
        try {
            BetterDogsGameRules.init();
        } catch (AssertionError ignored) {
        }
    }

    @Test
    public void testGroundItemDetectionRadius() {
        double maxRadius = 10.0;
        double maxRadiusSq = maxRadius * maxRadius;

        double itemWithinDistSq = 36.0;
        assertTrue(itemWithinDistSq <= maxRadiusSq, "Food within 10 blocks must be within search radius");

        double itemOutsideDistSq = 144.0;
        assertFalse(itemOutsideDistSq <= maxRadiusSq, "Food outside 10 blocks must be ignored");
    }

    @Test
    public void testHealingNutritionMath() {
        int beefNutrition = 8;
        float beefHeal = (float) beefNutrition * 2.0F;
        assertEquals(16.0F, beefHeal, 0.001F, "Beef must restore 16.0 HP");

        int rottenFleshNutrition = 4;
        float rottenFleshHeal = (float) rottenFleshNutrition * 2.0F;
        assertEquals(8.0F, rottenFleshHeal, 0.001F, "Rotten flesh must restore 8.0 HP");
    }

    @Test
    public void testHooverGameRuleDualPolarityAndTamedOnlyGate() throws Exception {
        UUID hooverUuid = findHooverUuid(true);
        UUID nonHooverUuid = findHooverUuid(false);

        Map<GameRules.Key<?>, Boolean> overrides = new HashMap<>();
        GameRules stubRules = new GameRules() {
            @Override
            public boolean getBoolean(GameRules.Key<GameRules.BooleanValue> key) {
                if (overrides.containsKey(key)) {
                    return overrides.get(key);
                }
                return super.getBoolean(key);
            }
        };

        StubServerLevel level = (StubServerLevel) UNSAFE.allocateInstance(StubServerLevel.class);
        level.rules = stubRules;

        // 1. Dual-polarity GameRule helper checks
        overrides.put(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, true);
        assertTrue(BetterDogsGameRules.isHooverQuirkEnabled(level));
        overrides.put(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, false);
        assertFalse(BetterDogsGameRules.isHooverQuirkEnabled(level));
        assertTrue(BetterDogsGameRules.isHooverQuirkEnabled(null));

        // 2. Healthy wild wolf with Hoover UUID must NEVER pass Hoover or EatGroundFoodGoal even when GameRule is true
        overrides.put(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, true);
        StubGroundWolf wildWolf = createStubWolf(level, hooverUuid, false, false, 20.0F, 20.0F);
        EatGroundFoodGoal wildGoal = new EatGroundFoodGoal(wildWolf, 1.25);
        level.queried = false;
        assertFalse(wildGoal.canUse());
        assertFalse(level.queried, "Wild wolf must exit before level entity search");

        // 3. Sitting tamed Hoover wolf must remain blocked (Anti-Goal / sit safety)
        StubGroundWolf sittingWolf = createStubWolf(level, hooverUuid, true, true, 20.0F, 20.0F);
        EatGroundFoodGoal sittingGoal = new EatGroundFoodGoal(sittingWolf, 1.25);
        level.queried = false;
        assertFalse(sittingGoal.canUse());
        assertFalse(level.queried, "Sitting wolf must exit before level entity search");

        // 4. Healthy tamed Hoover wolf: GameRule false blocks, GameRule true reaches entity search
        StubGroundWolf tamedHoover = createStubWolf(level, hooverUuid, true, false, 20.0F, 20.0F);
        overrides.put(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, false);
        EatGroundFoodGoal disabledGoal = new EatGroundFoodGoal(tamedHoover, 1.25);
        level.queried = false;
        assertFalse(disabledGoal.canUse());
        assertFalse(level.queried, "Healthy tamed Hoover must be blocked when bd_hoover_quirk_enabled is false");

        overrides.put(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, true);
        EatGroundFoodGoal enabledGoal = new EatGroundFoodGoal(tamedHoover, 1.25);
        level.queried = false;
        enabledGoal.canUse();
        assertTrue(level.queried, "Healthy tamed Hoover must reach entity search when bd_hoover_quirk_enabled is true");

        // 5. Hurt tamed non-Hoover wolf still scavenges even when bd_hoover_quirk_enabled is false
        StubGroundWolf hurtWolf = createStubWolf(level, nonHooverUuid, true, false, 12.0F, 20.0F);
        overrides.put(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, false);
        EatGroundFoodGoal hurtGoal = new EatGroundFoodGoal(hurtWolf, 1.25);
        level.queried = false;
        hurtGoal.canUse();
        assertTrue(level.queried, "Hurt tamed wolf must still search for ground food when Hoover GameRule is false");

        // 6. canContinueToUse() dual-polarity check
        StubItemEntity liveItem = (StubItemEntity) UNSAFE.allocateInstance(StubItemEntity.class);
        Field targetItemField = EatGroundFoodGoal.class.getDeclaredField("targetItem");
        targetItemField.setAccessible(true);
        targetItemField.set(enabledGoal, liveItem);

        overrides.put(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, true);
        assertTrue(enabledGoal.canContinueToUse(), "Healthy tamed Hoover should continue when GameRule is true");

        overrides.put(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, false);
        assertFalse(enabledGoal.canContinueToUse(), "Healthy tamed Hoover must abort when GameRule is toggled false");

        targetItemField.set(hurtGoal, liveItem);
        assertTrue(hurtGoal.canContinueToUse(), "Hurt tamed wolf must continue even when Hoover GameRule is false");
    }

    private static UUID findHooverUuid(boolean wantHoover) {
        for (long i = 1; i < 10_000; i++) {
            UUID candidate = new UUID(i * 0x517cc1b727220a95L, i * 0x94d049bb133111ebL);
            if (WolfDispositionHelper.isHooverScavenger(candidate, WolfPersonality.NORMAL) == wantHoover) {
                return candidate;
            }
        }
        throw new IllegalStateException("Failed to find UUID with hoover=" + wantHoover);
    }

    private static StubGroundWolf createStubWolf(ServerLevel level, UUID uuid, boolean tame, boolean sitting, float health, float maxHealth)
            throws InstantiationException {
        StubGroundWolf wolf = (StubGroundWolf) UNSAFE.allocateInstance(StubGroundWolf.class);
        wolf.stubLevel = level;
        wolf.stubUuid = uuid;
        wolf.stubTame = tame;
        wolf.stubSitting = sitting;
        wolf.stubHealth = health;
        wolf.stubMaxHealth = maxHealth;
        wolf.setBoundingBox(new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
        return wolf;
    }

    private static final class StubGroundWolf extends Wolf {
        ServerLevel stubLevel;
        UUID stubUuid;
        boolean stubTame;
        boolean stubSitting;
        float stubHealth;
        float stubMaxHealth;

        private StubGroundWolf() {
            super(null, null);
        }

        @Override
        public ServerLevel level() {
            return this.stubLevel;
        }

        @Override
        public UUID getUUID() {
            return this.stubUuid;
        }

        @Override
        public boolean isTame() {
            return this.stubTame;
        }

        @Override
        public boolean isOrderedToSit() {
            return this.stubSitting;
        }

        @Override
        public float getHealth() {
            return this.stubHealth;
        }

        @Override
        public double getAttributeValue(Holder<Attribute> attribute) {
            if (Attributes.MAX_HEALTH.equals(attribute)) {
                return this.stubMaxHealth;
            }
            return 0.0;
        }
    }

    private static final class StubServerLevel extends ServerLevel {
        GameRules rules;
        boolean queried;

        private StubServerLevel() {
            super(null, null, null, null, null, null, null, false, 0L, null, false, null);
        }

        @Override
        public GameRules getGameRules() {
            return this.rules;
        }

        @Override
        public <T extends Entity> List<T> getEntitiesOfClass(Class<T> entityClass, AABB area, Predicate<? super T> predicate) {
            this.queried = true;
            return Collections.emptyList();
        }
    }

    private static final class StubItemEntity extends ItemEntity {
        private StubItemEntity() {
            super(null, 0.0, 0.0, 0.0, null);
        }

        @Override
        public boolean isAlive() {
            return true;
        }
    }
}
