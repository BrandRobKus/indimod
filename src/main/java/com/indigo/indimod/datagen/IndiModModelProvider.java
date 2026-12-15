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
        blockModelGenerators.createTrivialCube(IndiModBlocks.ALGAE);
        blockModelGenerators.createTrivialCube(IndiModBlocks.CEILING_PANEL);
        blockModelGenerators.createTrivialCube(IndiModBlocks.POOL_TILE);
        blockModelGenerators.createTrivialCube(IndiModBlocks.ROTTED_PLANKS);
        blockModelGenerators.createTrivialCube(IndiModBlocks.BAROQUE_WALLPAPER);
        blockModelGenerators.createTrivialCube(IndiModBlocks.CHEVRON_WALLPAPER);
        blockModelGenerators.createTrivialCube(IndiModBlocks.OLD_WALLPAPER);
        blockModelGenerators.createTrivialCube(IndiModBlocks.ROTTING_WALLPAPER);
        blockModelGenerators.createTrivialCube(IndiModBlocks.STRIPED_WALLPAPER);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }
}
