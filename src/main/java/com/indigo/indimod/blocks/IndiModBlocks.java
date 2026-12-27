package com.indigo.indimod.blocks;

import com.indigo.indimod.IndiMod;
import com.indigo.indimod.items.IndiModItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;

import java.util.function.Function;

public class IndiModBlocks {

    private static final BlockBehaviour.StateArgumentPredicate<AABB> NEAR_PLANE_INTERSECTS_OUTLINE = (state, level, blockPos, nearPlaneBox) -> {
        for(AABB outlineBox : state.getOcclusionShape().toAabbs()) {
            if (outlineBox.move(blockPos).intersects(nearPlaneBox)) {
                return true;
            }
        }

        return false;
    };

    public static final Block ALGAE = registerBlock("algae",
            properties -> new LilyPadBlock(properties.strength(0.05f)
                    .requiresCorrectToolForDrops().sound(SoundType.LILY_PAD).pushReaction(PushReaction.POPPED).noOcclusion().mapColor(MapColor.PLANT)));

    public static final Block CEILING_PANEL = registerBlock("ceiling_panel",
            properties -> new Block(properties.strength(0.1f)
                    .requiresCorrectToolForDrops().sound(SoundType.BAMBOO)));

    public static final Block CEILING_PANEL_SLAB = registerBlock("ceiling_panel_slab",
            properties -> new SlabBlock(properties.strength(0.1f)
                    .requiresCorrectToolForDrops().sound(SoundType.BAMBOO)));

    public static final Block CEILING_PANEL_STAIRS = registerBlock("ceiling_panel_stairs",
            properties -> new StairBlock(IndiModBlocks.CEILING_PANEL.defaultBlockState(),
                    properties.strength(0.1f)));

    public static final Block CEILING_PANEL_WALL = registerBlock("ceiling_panel_wall",
            properties -> new SlabBlock(properties.strength(0.1f)
                    .requiresCorrectToolForDrops().sound(SoundType.BAMBOO)));

    public static final Block CEILING_PANEL_FENCE = registerBlock("ceiling_panel_fence",
            properties -> new FenceBlock(properties.strength(0.1f)
                    .requiresCorrectToolForDrops().sound(SoundType.BAMBOO)));

    public static final Block POOL_TILE = registerBlock("pool_tile",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.CINNABAR).requiresCorrectToolForDrops()));

    public static final Block POOL_TILE_SLAB = registerBlock("pool_tile_slab",
            properties -> new SlabBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.CINNABAR)));

    public static final Block POOL_TILE_STAIRS = registerBlock("pool_tile_stairs",
            properties -> new StairBlock(IndiModBlocks.POOL_TILE.defaultBlockState(),
                    properties.strength(1.5f)));

    public static final Block POOL_TILE_WALL = registerBlock("pool_tile_wall",
            properties -> new SlabBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.CINNABAR)));

    public static final Block POOL_TILE_FENCE = registerBlock("pool_tile_fence",
            properties -> new FenceBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.CINNABAR)));

    public static final Block ROTTED_PLANKS = registerBlock("rotted_planks",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHER_WOOD).requiresCorrectToolForDrops()
                    .instrument(NoteBlockInstrument.BASS).strength(2.0f, 3.0f).ignitedByLava()));

    public static final Block ROTTED_PLANK_SLAB = registerBlock("pool_tile_slab",
            properties -> new SlabBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHER_WOOD)
                    .instrument(NoteBlockInstrument.BASS).strength(2.0f, 3.0f).ignitedByLava()));

    public static final Block ROTTED_PLANK_STAIRS = registerBlock("pool_tile_stairs",
            properties -> new StairBlock(IndiModBlocks.ROTTED_PLANKS.defaultBlockState(),
                    properties.strength(0.5f)
                            .instrument(NoteBlockInstrument.BASS).strength(2.0f, 3.0f).ignitedByLava()));

    public static final Block ROTTED_PLANK_WALL = registerBlock("pool_tile_wall",
            properties -> new SlabBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHER_WOOD)
                    .instrument(NoteBlockInstrument.BASS).strength(2.0f, 3.0f).ignitedByLava()));

    public static final Block ROTTED_PLANK_FENCE = registerBlock("pool_tile_fence",
            properties -> new FenceBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHER_WOOD)
                    .instrument(NoteBlockInstrument.BASS).strength(2.0f, 3.0f).ignitedByLava()));

    public static final Block ROTTEN_FENCE_GATE = Blocks.register("rotten_fence_gate",
            properties -> new FenceGateBlock(IndiModWoodType.ROTTEN,
                    (properties), BlockBehaviour.Properties.of()
                    .mapColor(IndiModBlocks.ROTTED_PLANKS.defaultMapColor()).forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS).strength(2.0f, 3.0f).ignitedByLava()));

    public static final Block BAROQUE_WALLPAPER = registerBlock("wallpaper_baroque",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));

    public static final Block CHEVRON_WALLPAPER = registerBlock("wallpaper_chevron",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));

    public static final Block OLD_WALLPAPER = registerBlock("wallpaper_old",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));

    public static final Block ROTTING_WALLPAPER = registerBlock("wallpaper_rotting",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));

    public static final Block STRIPED_WALLPAPER = registerBlock("wallpaper_striped",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));

    public static final Block CLOCK = registerBlock("clock",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));


    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(IndiMod.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(IndiMod.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(IndiMod.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(IndiMod.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        IndiMod.LOGGER.info("The Blocks!");
    }
}
