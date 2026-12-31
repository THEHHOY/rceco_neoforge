package io.github.hhoy.rceco.block.entity;

import io.github.hhoy.rceco.RcEco;
import io.github.hhoy.rceco.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, RcEco.MODID);

    public static final Supplier<BlockEntityType<MoneyPrinterBlockEntity>> MONEY_PRINTER_BLOCKENTITY = BLOCK_ENTITY_TYPES.register(
            "printer_block_entity",
            () -> BlockEntityType.Builder.of(
                    MoneyPrinterBlockEntity::new,

                    ModBlocks.MONEY_PRINTER_BLOCK.get()
            ).build(null)
    );
}
