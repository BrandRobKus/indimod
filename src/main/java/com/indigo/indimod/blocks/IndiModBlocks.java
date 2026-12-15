package com.indigo.indimod.blocks;

import com.indigo.indimod.IndiMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class IndiModBlocks {

    public static final Block ALGAE = registerBlock("algae",
            properties -> new Block(properties.strength(0.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.LILY_PAD)));

    public static final Block CEILING_PANEL = registerBlock("ceiling_panel",
            properties -> new Block(properties.strength(1f)
                    .requiresCorrectToolForDrops().sound(SoundType.BAMBOO)));

    public static final Block POOL_TILE = registerBlock("pool_tile",
            properties -> new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.CINNABAR).requiresCorrectToolForDrops()));

    public static final Block ROTTED_PLANKS = registerBlock("rotted_planks",
            properties -> new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHER_WOOD).requiresCorrectToolForDrops()));

    public static final Block BAROQUE_WALLPAPER = registerBlock("wallpaper_baroque",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));

    public static final Block CHEVRON_WALLPAPER = registerBlock("wallpaper_chevron",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));

    public static final Block OLD_WALLPAPER = registerBlock("wallpaper_old",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));

    public static final Block ROTTING_WALLPAPER = registerBlock("wallpaper_rotting",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));

    public static final Block STRIPED_WALLPAPER = registerBlock("wallpaper_striped",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));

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
