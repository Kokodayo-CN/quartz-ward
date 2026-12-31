package com.example.quartzward;

import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;
import java.util.function.Predicate;

@Mod.EventBusSubscriber(modid = QuartzWardMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class QuartzSpawnHandler {
    private static final Predicate<BlockState> IS_WARD_QUARTZ =
            state -> state.is(QuartzTags.SPAWN_BLOCKING_QUARTZ);

    @SubscribeEvent
    public static void onPositionCheck(MobSpawnEvent.PositionCheck event) {
        if (event.getResult() == Event.Result.DENY) {
            return;
        }

        if (QuartzWardConfig.BLOCK_HOSTILE_ONLY.get()
                && event.getEntity().getType().getCategory() != MobCategory.MONSTER) {
            return;
        }

        MobSpawnType spawnType = event.getSpawnType();
        List<? extends String> blockedTypes = QuartzWardConfig.BLOCKED_SPAWN_TYPES.get();
        if (!blockedTypes.contains(spawnType.name())) {
            return;
        }

        ServerLevel level = event.getLevel().getLevel();
        double x = event.getX();
        double y = event.getY();
        double z = event.getZ();
        int radius = QuartzWardConfig.RADIUS.get();
        boolean spherical = QuartzWardConfig.USE_SPHERICAL_DISTANCE.get();

        if (isNearQuartzBlock(level, x, y, z, radius, spherical)) {
            event.setResult(Event.Result.DENY);
        }
    }

    private static boolean isNearQuartzBlock(ServerLevel level, double x, double y, double z,
                                             int radius, boolean spherical) {
        int minX = Mth.floor(x - radius);
        int maxX = Mth.floor(x + radius);
        int minY = Math.max(level.getMinBuildHeight(), Mth.floor(y - radius));
        int maxY = Math.min(level.getMaxBuildHeight() - 1, Mth.floor(y + radius));
        int minZ = Mth.floor(z - radius);
        int maxZ = Mth.floor(z + radius);

        double radiusSq = (double) radius * (double) radius;

        int minChunkX = SectionPos.blockToSectionCoord(minX);
        int maxChunkX = SectionPos.blockToSectionCoord(maxX);
        int minChunkZ = SectionPos.blockToSectionCoord(minZ);
        int maxChunkZ = SectionPos.blockToSectionCoord(maxZ);
        int minSecY = SectionPos.blockToSectionCoord(minY);
        int maxSecY = SectionPos.blockToSectionCoord(maxY);

        for (int cx = minChunkX; cx <= maxChunkX; cx++) {
            for (int cz = minChunkZ; cz <= maxChunkZ; cz++) {
                // Only inspect already-loaded chunks to avoid triggering chunk loads during spawning.
                LevelChunk chunk = level.getChunkSource().getChunkNow(cx, cz);
                if (chunk == null) {
                    continue;
                }

                LevelChunkSection[] sections = chunk.getSections();
                int baseX = SectionPos.sectionToBlockCoord(cx);
                int baseZ = SectionPos.sectionToBlockCoord(cz);

                int localMinX = Math.max(0, minX - baseX);
                int localMaxX = Math.min(15, maxX - baseX);
                int localMinZ = Math.max(0, minZ - baseZ);
                int localMaxZ = Math.min(15, maxZ - baseZ);

                for (int sy = minSecY; sy <= maxSecY; sy++) {
                    int secIdx = chunk.getSectionIndexFromSectionY(sy);
                    if (secIdx < 0 || secIdx >= sections.length) {
                        continue;
                    }

                    LevelChunkSection section = sections[secIdx];
                    // Fast palette check: skip entire 16x16x16 section if it contains no quartz blocks.
                    if (section.hasOnlyAir() || !section.maybeHas(IS_WARD_QUARTZ)) {
                        continue;
                    }

                    int baseY = SectionPos.sectionToBlockCoord(sy);
                    int localMinY = Math.max(0, minY - baseY);
                    int localMaxY = Math.min(15, maxY - baseY);

                    for (int ly = localMinY; ly <= localMaxY; ly++) {
                        int wy = baseY + ly;
                        double dy = (wy + 0.5) - y;
                        double dySq = dy * dy;
                        if (spherical && dySq > radiusSq) {
                            continue;
                        }

                        for (int lx = localMinX; lx <= localMaxX; lx++) {
                            int wx = baseX + lx;
                            double dx = (wx + 0.5) - x;
                            double dxySq = dx * dx + dySq;
                            if (spherical && dxySq > radiusSq) {
                                continue;
                            }

                            for (int lz = localMinZ; lz <= localMaxZ; lz++) {
                                if (spherical) {
                                    int wz = baseZ + lz;
                                    double dz = (wz + 0.5) - z;
                                    if (dxySq + dz * dz > radiusSq) {
                                        continue;
                                    }
                                }

                                if (section.getBlockState(lx, ly, lz).is(QuartzTags.SPAWN_BLOCKING_QUARTZ)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }

        return false;
    }

    private QuartzSpawnHandler() {
    }
}
