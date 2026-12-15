package com.indigo.indimod.creativemodetab;

import com.indigo.indimod.IndiMod;
import com.indigo.indimod.blocks.IndiModBlocks;
import com.indigo.indimod.items.IndiModItems;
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
                        output.accept(IndiModBlocks.POOL_TILE);
                        output.accept(IndiModBlocks.ROTTED_PLANKS);
                        output.accept(IndiModBlocks.BAROQUE_WALLPAPER);
                        output.accept(IndiModBlocks.CHEVRON_WALLPAPER);
                        output.accept(IndiModBlocks.OLD_WALLPAPER);
                        output.accept(IndiModBlocks.ROTTING_WALLPAPER);
                        output.accept(IndiModBlocks.STRIPED_WALLPAPER);
                    }).build());

    public static void registerModCreativeModeTabs() {
        IndiMod.LOGGER.info("The fuckass debug section we gotta clear out!");
    }
}
