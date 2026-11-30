// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
// Verified against: Minecraft 26.2
package net.vanillaoutsider.betterdogs;

import java.lang.reflect.Field;
import java.util.List;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.SharedConstants;
import net.minecraft.core.Holder;
import net.minecraft.server.Bootstrap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.vanillaoutsider.betterdogs.registry.BetterDogsGameRules;
import net.vanillaoutsider.betterdogs.util.WolfScavengeHelper;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sun.misc.Unsafe;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Step 21 & BL-BD-072: Autonomous Scavenging & Hoover Quirk Tests")
class GroundFeedingTest {

    private static final Unsafe UNSAFE = initUnsafe();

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
    static void setupMinecraftBootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        if (BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED == null) {
            BetterDogsGameRules.register();
        }
    }

    @Test
    @DisplayName("Assert empty and null stack healing calculation returns 0")
    void testEmptyStackHealing() {
        assertEquals(0.0f, WolfScavengeHelper.calculateHealAmount(null), 0.001f);
    }

    @Test
    @DisplayName("Assert strict null and invalid input safety across helper methods")
    void testNullSafety() {
        assertFalse(WolfScavengeHelper.isEdible(null, null));
        assertFalse(WolfScavengeHelper.canScavenge(null));
        assertDoesNotThrow(() -> WolfScavengeHelper.consumeGroundFood(null, null));
    }

    @Test
    @DisplayName("BL-BD-072: Dual-polarity GameRule and tamed/hurt/sitting scavenging matrix")
    void testDualPolarityHooverAndScavengeMatrix() throws Exception {
        GameRules enabledRules = new GameRules(List.of(
                BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED,
                BetterDogsGameRules.BD_ENABLE_REFUSE_GROUND_FOOD
        ));
        enabledRules.set(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, true, null);
        enabledRules.set(BetterDogsGameRules.BD_ENABLE_REFUSE_GROUND_FOOD, true, null);

        GameRules disabledRules = new GameRules(List.of(
                BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED,
                BetterDogsGameRules.BD_ENABLE_REFUSE_GROUND_FOOD
        ));
        disabledRules.set(BetterDogsGameRules.BD_HOOVER_QUIRK_ENABLED, false, null);
        disabledRules.set(BetterDogsGameRules.BD_ENABLE_REFUSE_GROUND_FOOD, true, null);

        StubServerLevel enabledLevel = (StubServerLevel) UNSAFE.allocateInstance(StubServerLevel.class);
        enabledLevel.init(enabledRules);
        StubServerLevel disabledLevel = (StubServerLevel) UNSAFE.allocateInstance(StubServerLevel.class);
        disabledLevel.init(disabledRules);

        StubWolf healthyTamedWolf = (StubWolf) UNSAFE.allocateInstance(StubWolf.class);
        healthyTamedWolf.init(enabledLevel, true, 20.0f, 20.0f, false);
        assertTrue(WolfScavengeHelper.canScavenge(healthyTamedWolf, true),
                "Healthy tamed Hoover dog must scavenge when BD_HOOVER_QUIRK_ENABLED is true");

        healthyTamedWolf.attachLevel(disabledLevel);
        assertFalse(WolfScavengeHelper.canScavenge(healthyTamedWolf, true),
                "Healthy tamed Hoover dog must NOT scavenge when BD_HOOVER_QUIRK_ENABLED is false");

        StubWolf healthyWildWolf = (StubWolf) UNSAFE.allocateInstance(StubWolf.class);
        healthyWildWolf.init(enabledLevel, false, 8.0f, 8.0f, false);
        assertFalse(WolfScavengeHelper.canScavenge(healthyWildWolf, true),
                "Healthy wild wolf must NEVER scavenge via Hoover even when rule is true");

        StubWolf hurtWildWolf = (StubWolf) UNSAFE.allocateInstance(StubWolf.class);
        hurtWildWolf.init(enabledLevel, false, 4.0f, 8.0f, false);
        assertTrue(WolfScavengeHelper.canScavenge(hurtWildWolf, false),
                "Hurt wild wolf must still scavenge to heal");

        StubWolf sittingTamedWolf = (StubWolf) UNSAFE.allocateInstance(StubWolf.class);
        sittingTamedWolf.init(enabledLevel, true, 20.0f, 20.0f, true);
        assertFalse(WolfScavengeHelper.canScavenge(sittingTamedWolf, true),
                "Sitting tamed Hoover dog must NOT scavenge ground food");
    }

    private static final class StubServerLevel extends ServerLevel {
        private GameRules gameRules;

        private StubServerLevel() {
            super(null, null, null, null, null, null, false, 0L, null, false);
        }

        void init(GameRules gameRules) {
            this.gameRules = gameRules;
        }

        @Override
        public GameRules getGameRules() {
            return this.gameRules;
        }

        @Override
        public boolean isClientSide() {
            return false;
        }
    }

    private static final class StubWolf extends Wolf {
        private Level level;
        private boolean tame;
        private float health;
        private float maxHealth;
        private boolean sitting;

        private StubWolf() {
            super(null, null);
        }

        void init(Level level, boolean tame, float health, float maxHealth, boolean sitting) {
            this.level = level;
            this.tame = tame;
            this.health = health;
            this.maxHealth = maxHealth;
            this.sitting = sitting;
        }

        void attachLevel(Level level) {
            this.level = level;
        }

        @Override public Level level() { return this.level; }
        @Override public boolean isAlive() { return true; }
        @Override public boolean isTame() { return this.tame; }
        @Override public float getHealth() { return this.health; }
        @Override public double getAttributeValue(Holder<Attribute> attribute) { return this.maxHealth; }
        @Override public boolean isInSittingPose() { return this.sitting; }
        @Override public int hashCode() { return System.identityHashCode(this); }
        @Override public boolean equals(Object obj) { return this == obj; }

        @Override
        public <A> A getAttachedOrCreate(AttachmentType<A> type, Supplier<A> initializer) {
            return initializer.get();
        }
    }
}
