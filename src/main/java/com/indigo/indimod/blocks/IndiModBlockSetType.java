package com.indigo.indimod.blocks;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Stream;

public record IndiModBlockSetType (String name, boolean canOpenByHand, boolean canOpenByWindCharge, boolean canButtonBeActivatedByArrows, IndiModBlockSetType.PressurePlateSensitivity pressurePlateSensitivity, SoundType soundType, SoundEvent doorClose, SoundEvent doorOpen, SoundEvent trapdoorClose, SoundEvent trapdoorOpen, SoundEvent pressurePlateClickOff, SoundEvent pressurePlateClickOn, SoundEvent buttonClickOff, SoundEvent buttonClickOn) {
    private static final Map<String, IndiModBlockSetType> TYPES = new Object2ObjectArrayMap();
    public static final Codec<IndiModBlockSetType> CODEC;

    public static final IndiModBlockSetType ROTTEN;

    public IndiModBlockSetType(final String name) {
        this(name, true, true, true, IndiModBlockSetType.PressurePlateSensitivity.EVERYTHING, SoundType.WOOD, SoundEvents.WOODEN_DOOR_CLOSE, SoundEvents.WOODEN_DOOR_OPEN, SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundEvents.WOODEN_TRAPDOOR_OPEN, SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_OFF, SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_ON, SoundEvents.WOODEN_BUTTON_CLICK_OFF, SoundEvents.WOODEN_BUTTON_CLICK_ON);
    }

    private static IndiModBlockSetType register(final IndiModBlockSetType type) {
        TYPES.put(type.name, type);
        return type;
    }

    public static Stream<IndiModBlockSetType> values() {
        return TYPES.values().stream();
    }

    static {
        Function var10000 = IndiModBlockSetType::name;
        Map var10001 = TYPES;
        Objects.requireNonNull(var10001);
        CODEC = Codec.stringResolver(var10000, var10001::get);
        ROTTEN = register(new IndiModBlockSetType("rotten"));
    }

    public static enum PressurePlateSensitivity {
        EVERYTHING,
        MOBS;
    }
}
