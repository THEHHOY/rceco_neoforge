package io.github.hhoy.rceco;

import com.mojang.logging.LogUtils;
import dan200.computercraft.api.ComputerCraftAPI;
import io.github.hhoy.rceco.block.ModBlocks;
import io.github.hhoy.rceco.block.MoneyPrinterBlock;
import io.github.hhoy.rceco.block.entity.ModBlockEntities;
import io.github.hhoy.rceco.component.ModComponents;
import io.github.hhoy.rceco.peripherals.GenericMoneyPrinterPeripheral;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

import io.github.hhoy.rceco.item.ModItems;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(RcEco.MODID)
public class RcEco {

    public static final String MODID = "rceco";

    private static final Logger LOGGER = LogUtils.getLogger();

    public RcEco(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.Register(modEventBus);
        ModItems.Register(modEventBus);
        CreativeTab.Register(modEventBus);
        ModBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);

        ModComponents.REGISTRAR.register(modEventBus);

        ComputerCraftAPI.registerGenericSource(new GenericMoneyPrinterPeripheral());
    }

}
