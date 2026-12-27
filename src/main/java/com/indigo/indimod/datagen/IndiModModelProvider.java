package com.indigo.indimod.datagen;

import com.indigo.indimod.blocks.IndiModBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;

public class IndiModModelProvider extends FabricModelProvider {
    public IndiModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.family(IndiModBlocks.CEILING_PANEL)
                .stairs(IndiModBlocks.CEILING_PANEL_STAIRS)
                .slab(IndiModBlocks.CEILING_PANEL_SLAB)
                .wall(IndiModBlocks.CEILING_PANEL_WALL);

        blockModelGenerators.family(IndiModBlocks.POOL_TILE)
                .stairs(IndiModBlocks.POOL_TILE_STAIRS)
                .slab(IndiModBlocks.POOL_TILE_SLAB)
                .wall(IndiModBlocks.POOL_TILE_WALL);

        blockModelGenerators.family(IndiModBlocks.OVERGROWN_TILE)
                .stairs(IndiModBlocks.OVERGROWN_TILE_STAIRS)
                .slab(IndiModBlocks.OVERGROWN_TILE_SLAB)
                .wall(IndiModBlocks.OVERGROWN_TILE_WALL);

        blockModelGenerators.family(IndiModBlocks.ROTTED_PLANKS)
                .stairs(IndiModBlocks.ROTTED_STAIRS)
                .slab(IndiModBlocks.ROTTED_SLAB)
                //.button(IndiModBlocks.ROTTED_BUTTON)
                //.pressurePlate(IndiModBlocks.ROTTED_PRESSURE_PLATE)
                .fence(IndiModBlocks.ROTTED_FENCE)
                //.fenceGate(IndiModBlocks.ROTTED_FENCE_GATE)
                .wall(IndiModBlocks.ROTTED_WALL);

        blockModelGenerators.family(IndiModBlocks.BAROQUE_WALLPAPER)
                .stairs(IndiModBlocks.BAROQUE_WALLPAPER_STAIRS)
                .slab(IndiModBlocks.BAROQUE_WALLPAPER_SLAB)
                .wall(IndiModBlocks.BAROQUE_WALLPAPER_WALL);

        blockModelGenerators.family(IndiModBlocks.CHEVRON_WALLPAPER)
                .stairs(IndiModBlocks.CHEVRON_WALLPAPER_STAIRS)
                .slab(IndiModBlocks.CHEVRON_WALLPAPER_SLAB)
                .wall(IndiModBlocks.CHEVRON_WALLPAPER_WALL);

        blockModelGenerators.family(IndiModBlocks.OLD_WALLPAPER)
                .stairs(IndiModBlocks.OLD_WALLPAPER_STAIRS)
                .slab(IndiModBlocks.OLD_WALLPAPER_SLAB)
                .wall(IndiModBlocks.OLD_WALLPAPER_WALL);

        blockModelGenerators.family(IndiModBlocks.ROTTING_WALLPAPER)
                .stairs(IndiModBlocks.ROTTING_WALLPAPER_STAIRS)
                .slab(IndiModBlocks.ROTTING_WALLPAPER_SLAB)
                .wall(IndiModBlocks.ROTTING_WALLPAPER_WALL);

        blockModelGenerators.family(IndiModBlocks.STRIPED_WALLPAPER)
                .stairs(IndiModBlocks.STRIPED_WALLPAPER_STAIRS)
                .slab(IndiModBlocks.STRIPED_WALLPAPER_SLAB)
                .wall(IndiModBlocks.STRIPED_WALLPAPER_WALL);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }
}
