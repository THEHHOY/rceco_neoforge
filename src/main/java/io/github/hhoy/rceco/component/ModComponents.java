package io.github.hhoy.rceco.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.hhoy.rceco.RcEco;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModComponents {
    public static final Codec<CoordinateComponent> BASIC_CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.INT.fieldOf("printerX").forGetter(CoordinateComponent::x),
                    Codec.INT.fieldOf("printerY").forGetter(CoordinateComponent::y),
                    Codec.INT.fieldOf("printerZ").forGetter(CoordinateComponent::z)
            ).apply(instance, CoordinateComponent::new)
    );
    public static final StreamCodec<ByteBuf, CoordinateComponent> BASIC_STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, CoordinateComponent::x,
            ByteBufCodecs.INT, CoordinateComponent::y,
            ByteBufCodecs.INT, CoordinateComponent::z,
            CoordinateComponent::new
    );

    public static final DeferredRegister.DataComponents REGISTRAR = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, "examplemod");

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<CoordinateComponent>> COORDINATE_COMP = REGISTRAR.registerComponentType(
            "basic",
            builder -> builder
                    // The codec to read/write the data to disk
                    .persistent(BASIC_CODEC)
                    // The codec to read/write the data across the network
                    .networkSynchronized(BASIC_STREAM_CODEC)
    );
}
