package com.indigo.indimod.creativemodetab;

import com.indigo.indimod.IndiMod;
import com.indigo.indimod.blocks.IndiModBlocks;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class DebugCreativeModeTab {
    public static final CreativeModeTab FLUORITE_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(IndiMod.MOD_ID, "indimod_blocks"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(IndiModBlocks.BAROQUE_WALLPAPER))
                    .title(Component.translatable("creativemodetab.indimod.indimod_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(IndiModBlocks.ALGAE);
                        output.accept(IndiModBlocks.CEILING_PANEL);
                        output.accept(IndiModBlocks.CEILING_PANEL_SLAB);
                        output.accept(IndiModBlocks.CEILING_PANEL_STAIRS);
                        output.accept(IndiModBlocks.CEILING_PANEL_WALL);
                        output.accept(IndiModBlocks.POOL_TILE);
                        output.accept(IndiModBlocks.CEILING_PANEL_SLAB);
                        output.accept(IndiModBlocks.CEILING_PANEL_STAIRS);
                        output.accept(IndiModBlocks.CEILING_PANEL_WALL);
                        output.accept(IndiModBlocks.ROTTED_PLANKS);
                        output.accept(IndiModBlocks.ROTTED_SLAB);
                        output.accept(IndiModBlocks.ROTTED_STAIRS);
                        output.accept(IndiModBlocks.ROTTED_WALL);
                        output.accept(IndiModBlocks.ROTTED_FENCE);
                        output.accept(IndiModBlocks.BAROQUE_WALLPAPER);
                        output.accept(IndiModBlocks.BAROQUE_WALLPAPER_SLAB);
                        output.accept(IndiModBlocks.BAROQUE_WALLPAPER_STAIRS);
                        output.accept(IndiModBlocks.BAROQUE_WALLPAPER_WALL);
                        output.accept(IndiModBlocks.CHEVRON_WALLPAPER);
                        output.accept(IndiModBlocks.CHEVRON_WALLPAPER_SLAB);
                        output.accept(IndiModBlocks.CHEVRON_WALLPAPER_STAIRS);
                        output.accept(IndiModBlocks.CHEVRON_WALLPAPER_WALL);
                        output.accept(IndiModBlocks.OLD_WALLPAPER);
                        output.accept(IndiModBlocks.OLD_WALLPAPER_SLAB);
                        output.accept(IndiModBlocks.OLD_WALLPAPER_STAIRS);
                        output.accept(IndiModBlocks.OLD_WALLPAPER_WALL);
                        output.accept(IndiModBlocks.ROTTING_WALLPAPER);
                        output.accept(IndiModBlocks.ROTTING_WALLPAPER_SLAB);
                        output.accept(IndiModBlocks.ROTTING_WALLPAPER_STAIRS);
                        output.accept(IndiModBlocks.ROTTING_WALLPAPER_WALL);
                        output.accept(IndiModBlocks.STRIPED_WALLPAPER);
                        output.accept(IndiModBlocks.STRIPED_WALLPAPER_SLAB);
                        output.accept(IndiModBlocks.STRIPED_WALLPAPER_STAIRS);
                        output.accept(IndiModBlocks.STRIPED_WALLPAPER_WALL);
                    }).build());

    public static void registerModCreativeModeTabs() {
        IndiMod.LOGGER.info("The fuckass debug section we gotta clear out!");
    }
}
