package com.example.quartzward;

import net.minecraft.world.entity.MobSpawnType;
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

public final class QuartzWardConfig {
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.IntValue RADIUS;
    public static final ForgeConfigSpec.BooleanValue USE_SPHERICAL_DISTANCE;
    public static final ForgeConfigSpec.BooleanValue BLOCK_HOSTILE_ONLY;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> BLOCKED_SPAWN_TYPES;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.comment("Settings for quartz blocks preventing mob spawns.").push("spawn_blocking");

        RADIUS = builder
                .comment("Radius (in blocks) around any quartz or smooth quartz block where mobs cannot spawn.")
                .defineInRange("radius", 16, 1, 64);

        USE_SPHERICAL_DISTANCE = builder
                .comment("If true, uses spherical (Euclidean) distance. If false, uses a cube region.")
                .define("useSphericalDistance", true);

        BLOCK_HOSTILE_ONLY = builder
                .comment("If true, only hostile monsters (MobCategory.MONSTER) are blocked. If false, all mobs are blocked.")
                .define("blockHostileOnly", false);

        BLOCKED_SPAWN_TYPES = builder
                .comment(
                        "MobSpawnType values blocked near quartz blocks.",
                        "Valid values include: NATURAL, CHUNK_GENERATION, SPAWNER, STRUCTURE, BREEDING, MOB_SUMMONED, JOCKEY, EVENT, CONVERSION, REINFORCEMENT, TRIGGERED, BUCKET, SPAWN_EGG, COMMAND, DISPENSER, PATROL"
                )
                .defineListAllowEmpty(
                        "blockedSpawnTypes",
                        List.of(
                                MobSpawnType.NATURAL.name(),
                                MobSpawnType.CHUNK_GENERATION.name(),
                                MobSpawnType.PATROL.name(),
                                MobSpawnType.REINFORCEMENT.name(),
                                MobSpawnType.STRUCTURE.name(),
                                MobSpawnType.SPAWNER.name()
                        ),
                        obj -> obj instanceof String s && isValidSpawnType(s)
                );

        builder.pop();
        SPEC = builder.build();
    }

    private static boolean isValidSpawnType(String name) {
        try {
            MobSpawnType.valueOf(name);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private QuartzWardConfig() {
    }
}
