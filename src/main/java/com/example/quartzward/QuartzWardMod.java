package com.example.quartzward;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(QuartzWardMod.MODID)
public class QuartzWardMod {
    public static final String MODID = "quartzward";

    public QuartzWardMod() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, QuartzWardConfig.SPEC);
    }
}
