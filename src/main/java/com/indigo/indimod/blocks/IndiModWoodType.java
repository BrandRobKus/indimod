package com.indigo.indimod.blocks;

import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public record IndiModWoodType(
            String name,
            IndiModBlockSetType setType,
            ResourceKey<BlockSoundSet> blockSoundSet,
            ResourceKey<BlockSoundSet> hangingSignSoundSet,
            SoundEvent fenceGateClose,
            SoundEvent fenceGateOpen
    ) {

        public static final IndiModWoodType ROTTED = new IndiModWoodType(
                "rotted",
                IndiModBlockSetType.ROTTED,
                BlockSoundSets.NETHER_WOOD,
                BlockSoundSets.NETHER_WOOD_HANGING_SIGN,
                SoundEvents.NETHER_WOOD_FENCE_GATE_CLOSE,
                SoundEvents.NETHER_WOOD_FENCE_GATE_OPEN
        );

        public IndiModWoodType(final String name, final IndiModBlockSetType setType) {
            this(name, setType, BlockSoundSets.WOOD, BlockSoundSets.HANGING_SIGN, SoundEvents.FENCE_GATE_CLOSE, SoundEvents.FENCE_GATE_OPEN);
        }
    }
