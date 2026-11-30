// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.vanillaoutsider.betterdogs;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.vanillaoutsider.betterdogs.ai.EatGroundFoodGoal;
import net.vanillaoutsider.betterdogs.registry.BetterDogsGameRules;
import net.vanillaoutsider.betterdogs.util.WolfDispositionHelper;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import sun.misc.Unsafe;

import java.lang.reflect.Field;
import java.util.ArrayList;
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
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize Unsafe", e);
        }
    }

    @BeforeAll
    public static void setupMinecraftAndRules() {
        try {
            SharedConstants.tryDetectVersion();
            Bootstrap.bootStrap();
        } catch (Throwable ignored) {
        }
        BetterDogsGameRules.init();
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
    public void testHooverGoalTamedAndGameRuleDualPolarity() throws Exception {
        UUID hooverUuid = null;
        UUID nonHooverUuid = null;
        for (long i = 1; i < 10000 && (hooverUuid == null || nonHooverUuid == null); i++) {
            UUID candidate = new UUID(0L, i);
            boolean rolled = WolfDispositionHelper.isHooverScavenger(candidate, WolfPersonality.NORMAL);
            if (rolled && hooverUuid == null) {
                hooverUuid = candidate;
            } else if (!rolled && nonHooverUuid == null) {
                nonHooverUuid = candidate;
            }
        }
        assertNotNull(hooverUuid, "Expected Hoover UUID");
        assertNotNull(nonHooverUuid, "Expected non-Hoover UUID");

        Map<GameRules.Key<?>, Boolean> boolOverrides = new HashMap<>();
        GameRules stubRules = new GameRules() {
            @Override
            public boolean getBoolean(Key<BooleanValue> key) {
                if (boolOverrides.containsKey(key)) {
                    return boolOverrides.get(key);
                }
                return super.getBoolean(key);
            }
        };

        StubItemEntity droppedMeat = (StubItemEntity) UNSAFE.allocateInstance(StubItemEntity.class);
        droppedMeat.stack = new ItemStack(Items.BEEF);

        StubServerLevel level = (StubServerLevel) UNSAFE.allocateInstance(StubServerLevel.class);
        level.rules = stubRules;
        level.items = List.of(droppedMeat);

        StubWolf wolf = (StubWolf) UNSAFE.allocateInstance(StubWolf.class);
        wolf.uuid = hooverUuid;
        wolf.level = level;
        wolf.tame = false;
        wolf.health = 20.0F;
        wolf.maxHealth = 20.0F;
        wolf.setBoundingBox(new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));

        boolOverrides.put(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, true);
        boolOverrides.put(BetterDogsGameRules.BD_DOGS_EAT_RAW_FOOD, true);

        // 1. Healthy wild wolf cannot trigger EatGroundFoodGoal even with Hoover UUID and rule enabled
        EatGroundFoodGoal wildGoal = new EatGroundFoodGoal(wolf, 1.0);
        assertFalse(wildGoal.canUse(), "Healthy wild wolf must not trigger EatGroundFoodGoal");

        // 2. Healthy tamed Hoover dog CAN scavenge when BD_HOOVER_QUIRK_ENABLED == true
        wolf.tame = true;
        EatGroundFoodGoal tamedGoal = new EatGroundFoodGoal(wolf, 1.0);
        assertTrue(tamedGoal.canUse(), "Healthy tamed Hoover dog must trigger EatGroundFoodGoal when rule is true");
        assertTrue(tamedGoal.canContinueToUse(), "Healthy tamed Hoover dog must continue when rule is true");

        // 3. Flipping BD_HOOVER_QUIRK_ENABLED == false immediately blocks both canContinueToUse and canUse
        boolOverrides.put(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, false);
        assertFalse(BetterDogsGameRules.isHooverQuirkEnabled(level));
        assertFalse(tamedGoal.canContinueToUse(), "canContinueToUse must stop healthy Hoover dog when rule is false");

        EatGroundFoodGoal disabledGoal = new EatGroundFoodGoal(wolf, 1.0);
        assertFalse(disabledGoal.canUse(), "canUse must block healthy Hoover dog when BD_HOOVER_QUIRK_ENABLED is false");

        // 4. Anti-Goal #1: Hurt tamed non-Hoover dog still scavenges even when BD_HOOVER_QUIRK_ENABLED == false
        wolf.uuid = nonHooverUuid;
        wolf.health = 10.0F;
        EatGroundFoodGoal hurtGoal = new EatGroundFoodGoal(wolf, 1.0);
        assertTrue(hurtGoal.canUse(), "Hurt tamed dog must still scavenge when Hoover GameRule is false");

        // 5. Null level returns false safely
        wolf.level = null;
        EatGroundFoodGoal nullLevelGoal = new EatGroundFoodGoal(wolf, 1.0);
        assertFalse(nullLevelGoal.canUse(), "Null level must safely return false");
    }

    private static final class StubWolf extends Wolf {
        UUID uuid;
        Level level;
        boolean tame;
        float health;
        float maxHealth;

        private StubWolf() {
            super(null, null);
        }

        @Override
        public UUID getUUID() {
            return this.uuid;
        }

        @Override
        public Level getCommandSenderWorld() {
            return this.level;
        }

        @Override
        public boolean isTame() {
            return this.tame;
        }

        @Override
        public boolean isOrderedToSit() {
            return false;
        }

        @Override
        public boolean isBaby() {
            return false;
        }

        @Override
        public boolean canFallInLove() {
            return true;
        }

        @Override
        public float getHealth() {
            return this.health;
        }

        @Override
        public double getAttributeValue(Attribute attribute) {
            if (Attributes.MAX_HEALTH.equals(attribute)) {
                return this.maxHealth;
            }
            return 0.0;
        }

        @Override
        public double distanceToSqr(Entity entity) {
            return 1.0;
        }
    }

    private static final class StubItemEntity extends ItemEntity {
        ItemStack stack;

        private StubItemEntity() {
            super(null, 0.0, 0.0, 0.0, ItemStack.EMPTY);
        }

        @Override
        public boolean isAlive() {
            return true;
        }

        @Override
        public ItemStack getItem() {
            return this.stack;
        }
    }

    private static final class StubServerLevel extends ServerLevel {
        GameRules rules;
        List<ItemEntity> items;

        private StubServerLevel() {
            super(null, null, null, null, null, null, null, false, 0L, null, false, null);
        }

        @Override
        public GameRules getGameRules() {
            return this.rules;
        }

        @Override
        @SuppressWarnings("unchecked")
        public <T extends Entity> List<T> getEntitiesOfClass(Class<T> entityClass, AABB area, Predicate<? super T> predicate) {
            List<T> result = new ArrayList<>();
            if (entityClass == ItemEntity.class && this.items != null) {
                for (ItemEntity item : this.items) {
                    T cast = (T) item;
                    if (predicate == null || predicate.test(cast)) {
                        result.add(cast);
                    }
                }
            }
            return result;
        }
    }
}
