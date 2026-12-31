package com.example.quartzward;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class QuartzTags {
    public static final TagKey<Block> SPAWN_BLOCKING_QUARTZ = TagKey.create(
            Registries.BLOCK,
            new ResourceLocation(QuartzWardMod.MODID, "spawn_blocking_quartz")
    );

    private QuartzTags() {
    }
}
