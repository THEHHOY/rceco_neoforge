package io.github.hhoy.rceco.peripherals;

import dan200.computercraft.api.lua.LuaFunction;
import dan200.computercraft.api.peripheral.GenericPeripheral;
import io.github.hhoy.rceco.RcEco;
import io.github.hhoy.rceco.block.entity.MoneyPrinterBlockEntity;
import net.minecraft.resources.ResourceLocation;

public class GenericMoneyPrinterPeripheral implements GenericPeripheral {
    @Override
    public String id() {
        return ResourceLocation.fromNamespaceAndPath(RcEco.MODID, "printer").toString();
    }

    @LuaFunction(mainThread = true)
    public void convert(MoneyPrinterBlockEntity printer, int value) {
        printer.convert(value);
    }
}
