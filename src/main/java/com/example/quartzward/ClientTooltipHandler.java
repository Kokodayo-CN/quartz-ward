package com.example.quartzward;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = QuartzWardMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class ClientTooltipHandler {
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        if (event.getItemStack().getItem() instanceof BlockItem blockItem
                && blockItem.getBlock().defaultBlockState().is(QuartzTags.SPAWN_BLOCKING_QUARTZ)) {
            int radius = QuartzWardConfig.RADIUS.get();
            event.getToolTip().add(
                    Component.translatable("tooltip.quartzward.spawn_block", radius)
                            .withStyle(ChatFormatting.AQUA)
            );
        }
    }

    private ClientTooltipHandler() {
    }
}
