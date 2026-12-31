package io.github.hhoy.rceco.block;

import io.github.hhoy.rceco.RcEco;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(RcEco.MODID);

    public static final DeferredBlock<MoneyPrinterBlock> MONEY_PRINTER_BLOCK = BLOCKS.register("printer", () -> new MoneyPrinterBlock(BlockBehaviour.Properties.of()
            .destroyTime(2f)
            .sound(SoundType.METAL)
    ));

    public static void Register(IEventBus bus) { BLOCKS.register(bus); }
}
