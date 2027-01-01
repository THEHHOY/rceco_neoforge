package io.github.hhoy.rceco.item;

import io.github.hhoy.rceco.block.ModBlocks;
import io.github.hhoy.rceco.component.CoordinateComponent;
import io.github.hhoy.rceco.component.ModComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import io.github.hhoy.rceco.RcEco;
import net.neoforged.bus.api.IEventBus;

public class ModItems {
    private static final DeferredRegister<Item> Items = DeferredRegister.create(BuiltInRegistries.ITEM,RcEco.MODID);
    public static DeferredHolder<Item,Item> ONE_BILL = Items.register("1_dollar_bill", () -> new Money(new Item.Properties().stacksTo(64)
            .component(ModComponents.COORDINATES, new BlockPos(0,0,0))
            ,1));
    public static DeferredHolder<Item,Item> FIVE_BILL = Items.register("5_dollar_bill", () -> new Money(new Item.Properties().stacksTo(64)
            .component(ModComponents.COORDINATES, new BlockPos(0,0,0)),5));
    public static DeferredHolder<Item,Item> TEN_BILL = Items.register("10_dollar_bill", () -> new Money(new Item.Properties().stacksTo(64)
            .component(ModComponents.COORDINATES, new BlockPos(0,0,0)),10));
    public static DeferredHolder<Item,Item> TWENTY_BILL = Items.register("20_dollar_bill", () -> new Money(new Item.Properties().stacksTo(64)
            .component(ModComponents.COORDINATES, new BlockPos(0,0,0)),20));
    public static DeferredHolder<Item,Item> FIFTY_BILL = Items.register("50_dollar_bill", () -> new Money(new Item.Properties().stacksTo(64)
            .component(ModComponents.COORDINATES, new BlockPos(0,0,0)),50));
    public static DeferredHolder<Item,Item> MONEY_PRINTER = Items.register("printer", () -> new BlockItem(ModBlocks.MONEY_PRINTER_BLOCK.get(),new Item.Properties().stacksTo(64)));
    public static DeferredHolder<Item,Item> MAGNIFYING_GLASS = Items.register("magnifying_glass", () -> new MagnifyingGlass(new Item.Properties().stacksTo(64)));
    public static DeferredHolder<Item,Item> WALLET = Items.register("wallet", () -> new Wallet(new Item.Properties().stacksTo(1)));

    public static void Register(IEventBus bus) {
        Items.register(bus);
    }
}
