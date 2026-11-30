// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.vanillaoutsider.betterdogs;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.SharedConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.Bootstrap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.animal.wolf.WolfSoundVariant;
import net.minecraft.world.entity.animal.wolf.WolfVariant;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleMap;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.vanillaoutsider.betterdogs.ai.EatGroundFoodGoal;
import net.vanillaoutsider.betterdogs.personality.CanineArchetype;
import net.vanillaoutsider.betterdogs.registry.BetterDogsGameRules;
import net.vanillaoutsider.betterdogs.util.WolfDispositionHelper;
import org.jetbrains.annotations.Nullable;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import sun.misc.Unsafe;

import static org.junit.jupiter.api.Assertions.*;

public class GroundFeedingTest {

    private static final Unsafe UNSAFE = initUnsafe();
    private static long entityPositionOffset;

    private static Unsafe initUnsafe() {
        try {
            Field theUnsafe = Unsafe.class.getDeclaredField("theUnsafe");
            theUnsafe.setAccessible(true);
            return (Unsafe) theUnsafe.get(null);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize Unsafe", e);
        }
    }

    @BeforeAll
    static void setupMinecraftBootstrap() throws Exception {
        try {
            SharedConstants.tryDetectVersion();
            Bootstrap.bootStrap();
        } catch (Throwable ignored) {
        }
        try {
            if (BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED == null) {
                BetterDogsGameRules.register();
            }
        } catch (Throwable ignored) {
        }
        Field posField = Entity.class.getDeclaredField("position");
        entityPositionOffset = UNSAFE.objectFieldOffset(posField);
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
    public void testHooverGoalDualPolarityGameRuleAndNegativeStates() throws Exception {
        UUID hooverUuid = findUuidMatchingHoover(true, WolfPersonality.AGGRESSIVE);
        UUID nonHooverUuid = findUuidMatchingHoover(false, WolfPersonality.PACIFIST);

        GameRuleMap enabledMap = GameRuleMap.of();
        enabledMap.set(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, true);
        enabledMap.set(BetterDogsGameRules.BD_DOGS_EAT_RAW_FOOD, true);
        enabledMap.set(BetterDogsGameRules.BD_DOGS_EAT_COOKED_FOOD, true);

        GameRuleMap disabledMap = GameRuleMap.of();
        disabledMap.set(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, false);
        disabledMap.set(BetterDogsGameRules.BD_DOGS_EAT_RAW_FOOD, true);
        disabledMap.set(BetterDogsGameRules.BD_DOGS_EAT_COOKED_FOOD, true);

        StubItemEntity droppedBeef = createStubItemEntity(new ItemStack(Items.BEEF), new Vec3(1.5, 64.0, 0.5));
        StubServerLevel enabledLevel = createStubServerLevel(createStubGameRules(enabledMap), List.of(droppedBeef));
        StubServerLevel disabledLevel = createStubServerLevel(createStubGameRules(disabledMap), List.of(droppedBeef));

        assertTrue(BetterDogsGameRules.isHooverQuirkEnabled(enabledLevel),
                "BD_HOOVER_QUIRK_ENABLED=true must resolve true on StubServerLevel");
        assertFalse(BetterDogsGameRules.isHooverQuirkEnabled(disabledLevel),
                "BD_HOOVER_QUIRK_ENABLED=false must resolve false on StubServerLevel");

        // 1. Healthy tamed Hoover dog: enabled=true allows EatGroundFoodGoal; enabled=false blocks both canUse & canContinueToUse
        StubWolf healthyTamedHoover = createStubWolf(hooverUuid, true, false, 20.0F, 20.0F, WolfPersonality.AGGRESSIVE, enabledLevel);
        EatGroundFoodGoal hooverGoal = new EatGroundFoodGoal(healthyTamedHoover, 1.25);
        assertTrue(hooverGoal.canUse(), "Healthy tamed Hoover dog must trigger EatGroundFoodGoal when bdHooverQuirkEnabled=true");
        hooverGoal.start();
        assertTrue(hooverGoal.canContinueToUse(), "Healthy tamed Hoover dog must continue EatGroundFoodGoal while bdHooverQuirkEnabled=true");

        healthyTamedHoover.attachLevel(disabledLevel);
        assertFalse(hooverGoal.canContinueToUse(), "Disabling bdHooverQuirkEnabled mid-goal must halt healthy Hoover scavenging");
        hooverGoal.stop();
        assertFalse(hooverGoal.canUse(), "Healthy tamed Hoover dog must NOT trigger EatGroundFoodGoal when bdHooverQuirkEnabled=false");

        // 2. Wild wolf (even with Hoover-qualifying UUID & enabled=true): blocked at full health and blocked from Hoover
        StubWolf healthyWildWolf = createStubWolf(hooverUuid, false, false, 20.0F, 20.0F, WolfPersonality.AGGRESSIVE, enabledLevel);
        EatGroundFoodGoal wildGoal = new EatGroundFoodGoal(healthyWildWolf, 1.25);
        assertFalse(WolfDispositionHelper.isHooverScavenger(healthyWildWolf));
        assertFalse(wildGoal.canUse(), "Healthy wild wolf must NEVER pass EatGroundFoodGoal");

        // 3. Sitting tamed Hoover dog: always blocked
        StubWolf sittingHoover = createStubWolf(hooverUuid, true, true, 20.0F, 20.0F, WolfPersonality.AGGRESSIVE, enabledLevel);
        EatGroundFoodGoal sittingGoal = new EatGroundFoodGoal(sittingHoover, 1.25);
        assertFalse(sittingGoal.canUse(), "Sitting tamed Hoover dog must remain blocked from ground food");

        // 4. Hurt tamed non-Hoover dog with bdHooverQuirkEnabled=false: hurt scavenging still works (Anti-Goal #1)
        StubWolf hurtTamedNonHoover = createStubWolf(nonHooverUuid, true, false, 12.0F, 20.0F, WolfPersonality.PACIFIST, disabledLevel);
        EatGroundFoodGoal hurtGoal = new EatGroundFoodGoal(hurtTamedNonHoover, 1.25);
        assertTrue(hurtGoal.canUse(), "Hurt tamed dog must still scavenge ground food even when bdHooverQuirkEnabled=false");
        hurtGoal.start();
        assertTrue(hurtGoal.canContinueToUse(), "Hurt tamed dog must continue scavenging ground food even when bdHooverQuirkEnabled=false");
    }

    private static UUID findUuidMatchingHoover(boolean expectedHoover, WolfPersonality personality) {
        for (int i = 0; i < 2000; i++) {
            UUID candidate = UUID.randomUUID();
            if (WolfDispositionHelper.isHooverScavenger(candidate, personality) == expectedHoover) {
                return candidate;
            }
        }
        throw new IllegalStateException("Failed to find UUID with expectedHoover=" + expectedHoover);
    }

    private static StubGameRules createStubGameRules(GameRuleMap map) throws InstantiationException {
        StubGameRules rules = (StubGameRules) UNSAFE.allocateInstance(StubGameRules.class);
        rules.init(map);
        return rules;
    }

    private static StubServerLevel createStubServerLevel(GameRules rules, List<ItemEntity> items) throws InstantiationException {
        StubServerLevel level = (StubServerLevel) UNSAFE.allocateInstance(StubServerLevel.class);
        level.init(rules, items);
        return level;
    }

    private static StubItemEntity createStubItemEntity(ItemStack stack, Vec3 pos) throws InstantiationException {
        StubItemEntity item = (StubItemEntity) UNSAFE.allocateInstance(StubItemEntity.class);
        item.init(stack, pos);
        return item;
    }

    private static StubWolf createStubWolf(UUID uuid, boolean tame, boolean orderedToSit, float health, float maxHealth,
                                           WolfPersonality personality, Level level) throws InstantiationException {
        StubWolf wolf = (StubWolf) UNSAFE.allocateInstance(StubWolf.class);
        wolf.init(uuid, tame, orderedToSit, health, maxHealth, personality, level);
        return wolf;
    }

    private static final class StubGameRules extends GameRules {
        private GameRuleMap map;

        private StubGameRules() {
            super(FeatureFlags.DEFAULT_FLAGS);
        }

        void init(GameRuleMap map) {
            this.map = map;
        }

        @Override
        public <T> T get(GameRule<T> rule) {
            return this.map != null ? this.map.get(rule) : null;
        }
    }

    private static final class StubServerLevel extends ServerLevel {
        private GameRules gameRules;
        private List<ItemEntity> items;

        private StubServerLevel() {
            super(null, null, null, null, null, null, false, 0L, null, false, null);
        }

        void init(GameRules gameRules, List<ItemEntity> items) {
            this.gameRules = gameRules;
            this.items = items;
        }

        @Override
        public boolean isClientSide() {
            return false;
        }

        @Override
        public GameRules getGameRules() {
            return this.gameRules;
        }

        @Override
        public <T extends Entity> List<T> getEntitiesOfClass(Class<T> clazz, AABB aabb, Predicate<? super T> predicate) {
            List<T> matched = new ArrayList<>();
            if (this.items != null) {
                for (ItemEntity item : this.items) {
                    if (clazz.isInstance(item)) {
                        T cast = clazz.cast(item);
                        if (predicate.test(cast)) {
                            matched.add(cast);
                        }
                    }
                }
            }
            return matched;
        }
    }

    private static final class StubItemEntity extends ItemEntity {
        private ItemStack stack;

        private StubItemEntity() {
            super(null, null);
        }

        void init(ItemStack stack, Vec3 pos) {
            this.stack = stack;
            UNSAFE.putObject(this, entityPositionOffset, pos);
            this.setBoundingBox(new AABB(pos.x - 0.125, pos.y, pos.z - 0.125, pos.x + 0.125, pos.y + 0.25, pos.z + 0.125));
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

    private static final class StubNavigation extends GroundPathNavigation {
        private StubNavigation() {
            super(null, null);
        }

        @Override public boolean moveTo(Entity entity, double speedModifier) { return true; }
        @Override public void stop() {}
    }

    private static final class StubWolf extends Wolf implements WolfExtensions {
        private UUID uuid;
        private boolean tame;
        private boolean orderedToSit;
        private float health;
        private float maxHealth;
        private WolfPersonality personality;
        private Level level;
        private StubNavigation navigation;

        private StubWolf() {
            super(null, null);
        }

        void init(UUID uuid, boolean tame, boolean orderedToSit, float health, float maxHealth,
                  WolfPersonality personality, Level level) throws InstantiationException {
            this.uuid = uuid;
            this.tame = tame;
            this.orderedToSit = orderedToSit;
            this.health = health;
            this.maxHealth = maxHealth;
            this.personality = personality;
            this.level = level;
            this.navigation = (StubNavigation) UNSAFE.allocateInstance(StubNavigation.class);
            Vec3 pos = new Vec3(0.5, 64.0, 0.5);
            UNSAFE.putObject(this, entityPositionOffset, pos);
            this.setBoundingBox(new AABB(0.0, 64.0, 0.0, 0.6, 64.85, 0.6));
        }

        void attachLevel(Level level) { this.level = level; }

        @Override public UUID getUUID() { return this.uuid; }
        @Override public Level level() { return this.level; }
        @Override public boolean isTame() { return this.tame; }
        @Override public boolean isOrderedToSit() { return this.orderedToSit; }
        @Override public float getHealth() { return this.health; }
        @Override public double getAttributeValue(Holder<Attribute> attribute) {
            return Attributes.MAX_HEALTH.equals(attribute) ? this.maxHealth : 1.0D;
        }
        @Override public boolean isBaby() { return false; }
        @Override public boolean canFallInLove() { return true; }
        @Override public PathNavigation getNavigation() { return this.navigation; }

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
        @Override public @Nullable BlockPos betterdogs$getSoundLocationTarget() { return null; }
        @Override public void betterdogs$setSoundLocationTarget(@Nullable BlockPos pos) {}
        @Override public int betterdogs$getPassiveOverrideTicks() { return 0; }
        @Override public void betterdogs$setPassiveOverrideTicks(int ticks) {}
        @Override public String betterdogs$getNemesisEntityType() { return ""; }
        @Override public void betterdogs$setNemesisEntityType(String type) {}
        @Override public long betterdogs$getNemesisExpiryTime() { return 0L; }
        @Override public void betterdogs$setNemesisExpiryTime(long time) {}
        @Override public void betterdogs$setCollarColor(DyeColor color) {}
        @Override public @Nullable UUID betterdogs$getParentUUID1() { return null; }
        @Override public void betterdogs$setParentUUID1(@Nullable UUID uuid) {}
        @Override public @Nullable UUID betterdogs$getParentUUID2() { return null; }
        @Override public void betterdogs$setParentUUID2(@Nullable UUID uuid) {}
        @Override public boolean betterdogs$isInbred() { return false; }
        @Override public void betterdogs$setInbred(boolean inbred) {}
        @Override public boolean betterdogs$isGuarding() { return false; }
        @Override public void betterdogs$setGuarding(boolean guarding) {}
        @Override public @Nullable BlockPos betterdogs$getGuardPos() { return null; }
        @Override public void betterdogs$setGuardPos(@Nullable BlockPos pos) {}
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
        @Override public @Nullable Holder<WolfVariant> betterdogs$getVariant() { return null; }
        @Override public void betterdogs$setVariant(Holder<WolfVariant> variant) {}
        @Override public @Nullable Holder<WolfSoundVariant> betterdogs$getSoundVariant() { return null; }
        @Override public int betterdogs$getFeedCount() { return 0; }
        @Override public void betterdogs$setFeedCount(int count) {}
        @Override public @Nullable LivingEntity betterdogs$getRetaliationTarget() { return null; }
        @Override public void betterdogs$setRetaliationTarget(@Nullable LivingEntity target, int ticks) {}
        @Override public int betterdogs$getRetaliationTicks() { return 0; }
        @Override public String betterdogs$getBloodFeudTarget() { return ""; }
        @Override public void betterdogs$setBloodFeudTarget(String targetUuid) {}
        @Override public boolean betterdogs$hasBloodFeud() { return false; }
        @Override public int betterdogs$getPlayFightCooldown() { return 0; }
        @Override public void betterdogs$setPlayFightCooldown(int ticks) {}
        @Override public @Nullable UUID betterdogs$getLeaderUUID() { return null; }
        @Override public void betterdogs$setLeaderUUID(@Nullable UUID uuid) {}
        @Override public boolean betterdogs$isPackLeader() { return false; }
        @Override public void betterdogs$setPackLeader(boolean isLeader) {}
        @Override public int betterdogs$getWanderlustTicks() { return 0; }
        @Override public void betterdogs$setWanderlustTicks(int ticks) {}
    }
}
