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

public record IndiModWoodType (String name, IndiModBlockSetType setType, SoundType soundType, SoundType hangingSignSoundType, SoundEvent fenceGateClose, SoundEvent fenceGateOpen) {
    private static final Map<String, IndiModWoodType> TYPES = new Object2ObjectArrayMap();
    public static final Codec<IndiModWoodType> CODEC;
    public static final IndiModWoodType ROTTEN;

    public IndiModWoodType(final String name, final IndiModBlockSetType setType) {
        this(name, setType, SoundType.WOOD, SoundType.HANGING_SIGN, SoundEvents.FENCE_GATE_CLOSE, SoundEvents.FENCE_GATE_OPEN);
    }

    private static IndiModWoodType register(final IndiModWoodType type) {
        TYPES.put(type.name(), type);
        return type;
    }

    public static Stream<IndiModWoodType> values() {
        return TYPES.values().stream();
    }

    static {
        Function var10000 = IndiModWoodType::name;
        Map var10001 = TYPES;
        Objects.requireNonNull(var10001);
        CODEC = Codec.stringResolver(var10000, var10001::get);
        ROTTEN = register(new IndiModWoodType("rotten", IndiModBlockSetType.ROTTEN));
    }
}
