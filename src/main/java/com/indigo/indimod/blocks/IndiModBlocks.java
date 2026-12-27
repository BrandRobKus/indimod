package com.indigo.indimod.blocks;

import com.indigo.indimod.IndiMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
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
            properties -> new AlgaeBlock(properties.strength(0.05f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.LILY_PAD).pushReaction(PushReaction.POPPED).noOcclusion().mapColor(MapColor.PLANT)));

    //Ceiling Panels

    public static final Block CEILING_PANEL = registerBlock("ceiling_panel",
            properties -> new Block(properties.strength(0.1f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.BAMBOO)));

    public static final Block CEILING_PANEL_SLAB = registerBlock("ceiling_panel_slab",
            properties -> new SlabBlock(properties.strength(0.1f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.BAMBOO)));

    public static final Block CEILING_PANEL_STAIRS = registerBlock("ceiling_panel_stairs",
            properties -> new StairBlock(IndiModBlocks.CEILING_PANEL.defaultBlockState(),
                    properties.strength(0.1f)));

    public static final Block CEILING_PANEL_WALL = registerBlock("ceiling_panel_wall",
            properties -> new WallBlock(properties.strength(0.1f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.BAMBOO)));

    //Pool Tiles

    public static final Block POOL_TILE = registerBlock("pool_tile",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.CINNABAR).requiresCorrectToolForDrops()));

    public static final Block POOL_TILE_SLAB = registerBlock("pool_tile_slab",
            properties -> new SlabBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.CINNABAR)));

    public static final Block POOL_TILE_STAIRS = registerBlock("pool_tile_stairs",
            properties -> new StairBlock(IndiModBlocks.POOL_TILE.defaultBlockState(),
                    properties.strength(1.5f)));

    public static final Block POOL_TILE_WALL = registerBlock("pool_tile_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.CINNABAR)));

    public static final Block OVERGROWN_TILE = registerBlock("overgrown_tile",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.CINNABAR).requiresCorrectToolForDrops()));

    public static final Block OVERGROWN_TILE_SLAB = registerBlock("overgrown_tile_slab",
            properties -> new SlabBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.CINNABAR)));

    public static final Block OVERGROWN_TILE_STAIRS = registerBlock("overgrown_tile_stairs",
            properties -> new StairBlock(IndiModBlocks.POOL_TILE.defaultBlockState(),
                    properties.strength(1.5f)));

    public static final Block OVERGROWN_TILE_WALL = registerBlock("overgrown_tile_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.CINNABAR)));

    //rotted

    public static final Block ROTTED_PLANKS = registerBlock("rotted_planks",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.NETHER_WOOD).requiresCorrectToolForDrops()
                    .instrument(NoteBlockInstrument.BASS).strength(2.0f, 3.0f).ignitedByLava()));

    public static final Block ROTTED_SLAB = registerBlock("rotted_slab",
            properties -> new SlabBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.NETHER_WOOD)
                    .instrument(NoteBlockInstrument.BASS).strength(2.0f, 3.0f).ignitedByLava()));

    public static final Block ROTTED_STAIRS = registerBlock("rotted_stairs",
            properties -> new StairBlock(IndiModBlocks.ROTTED_PLANKS.defaultBlockState(),
                    properties.strength(0.5f)
                            .instrument(NoteBlockInstrument.BASS).strength(2.0f, 3.0f).ignitedByLava()));

    public static final Block ROTTED_WALL = registerBlock("rotted_wall",
            properties -> new WallBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.NETHER_WOOD)
                    .instrument(NoteBlockInstrument.BASS).strength(2.0f, 3.0f).ignitedByLava()));

    public static final Block ROTTED_FENCE = registerBlock("rotted_fence",
            properties -> new FenceBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.NETHER_WOOD)
                    .instrument(NoteBlockInstrument.BASS).strength(2.0f, 3.0f).ignitedByLava()));

    /* public static final Block ROTTED_FENCE_GATE = registerBlock(
            "rotted_fence_gate",
            properties -> new FenceGateBlock(WoodType.ROTTED, properties),
            BlockBehaviour.Properties.of()
                    .mapColor(IndiModBlocks.ROTTED_PLANKS.defaultMapColor())
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .ignitedByLava()
    );

     */

    //wallpapers

    public static final Block BAROQUE_WALLPAPER = registerBlock("wallpaper_baroque",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block BAROQUE_WALLPAPER_SLAB = registerBlock("wallpaper_baroque_slab",
            properties -> new SlabBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block BAROQUE_WALLPAPER_STAIRS = registerBlock("wallpaper_baroque_stairs",
            properties -> new StairBlock(IndiModBlocks.BAROQUE_WALLPAPER.defaultBlockState(),
                    properties.strength(0.5f)));

    public static final Block BAROQUE_WALLPAPER_WALL = registerBlock("wallpaper_baroque_wall",
            properties -> new WallBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block CHEVRON_WALLPAPER = registerBlock("wallpaper_chevron",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block CHEVRON_WALLPAPER_SLAB = registerBlock("wallpaper_chevron_slab",
            properties -> new SlabBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block CHEVRON_WALLPAPER_STAIRS = registerBlock("wallpaper_chevron_stairs",
            properties -> new StairBlock(IndiModBlocks.BAROQUE_WALLPAPER.defaultBlockState(),
                    properties.strength(0.5f)));

    public static final Block CHEVRON_WALLPAPER_WALL = registerBlock("wallpaper_chevron_wall",
            properties -> new WallBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block OLD_WALLPAPER = registerBlock("wallpaper_old",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block OLD_WALLPAPER_SLAB = registerBlock("wallpaper_old_slab",
            properties -> new SlabBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block OLD_WALLPAPER_STAIRS = registerBlock("wallpaper_old_stairs",
            properties -> new StairBlock(IndiModBlocks.BAROQUE_WALLPAPER.defaultBlockState(),
                    properties.strength(0.5f)));

    public static final Block OLD_WALLPAPER_WALL = registerBlock("wallpaper_old_wall",
            properties -> new WallBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block ROTTING_WALLPAPER = registerBlock("wallpaper_rotting",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block ROTTING_WALLPAPER_SLAB = registerBlock("wallpaper_rotting_slab",
            properties -> new SlabBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block ROTTING_WALLPAPER_STAIRS = registerBlock("wallpaper_rotting_stairs",
            properties -> new StairBlock(IndiModBlocks.BAROQUE_WALLPAPER.defaultBlockState(),
                    properties.strength(0.5f)));

    public static final Block ROTTING_WALLPAPER_WALL = registerBlock("wallpaper_rotting_wall",
            properties -> new WallBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block STRIPED_WALLPAPER = registerBlock("wallpaper_striped",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block STRIPED_WALLPAPER_SLAB = registerBlock("wallpaper_striped_slab",
            properties -> new SlabBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block STRIPED_WALLPAPER_STAIRS = registerBlock("wallpaper_striped_stairs",
            properties -> new StairBlock(IndiModBlocks.BAROQUE_WALLPAPER.defaultBlockState(),
                    properties.strength(0.5f)));

    public static final Block STRIPED_WALLPAPER_WALL = registerBlock("wallpaper_striped_wall",
            properties -> new WallBlock(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)));

    public static final Block CLOCK = registerBlock("clock",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOD)));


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
