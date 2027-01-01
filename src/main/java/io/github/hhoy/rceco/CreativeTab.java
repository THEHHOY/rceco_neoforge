package io.github.hhoy.rceco;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import io.github.hhoy.rceco.item.ModItems;
import net.neoforged.bus.api.IEventBus;

public class CreativeTab {
    private static final DeferredRegister<CreativeModeTab> REGISTRAR = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RcEco.MODID);

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> RCECO_TAB = REGISTRAR.register("example", () -> CreativeModeTab.builder()
            // Set name of tab to display
            .title(Component.translatable("item_group." + RcEco.MODID + ".main"))
            // Set icon of creative tab
            .icon(() -> new ItemStack(ModItems.ONE_BILL.get()))
            // Add default items to tab
            .displayItems((params, output) -> {
                output.accept(ModItems.MONEY_PRINTER.get());
                output.accept(ModItems.MAGNIFYING_GLASS.get());
                output.accept(ModItems.ONE_BILL.get());
                output.accept(ModItems.FIVE_BILL.get());
                output.accept(ModItems.TEN_BILL.get());
                output.accept(ModItems.TWENTY_BILL.get());
                output.accept(ModItems.FIFTY_BILL.get());
                output.accept(ModItems.WALLET.get());
            })
            .build()
    );
    public static void Register(IEventBus bus) {
        REGISTRAR.register(bus);
    }
}
