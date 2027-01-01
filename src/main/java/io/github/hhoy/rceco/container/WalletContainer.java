package io.github.hhoy.rceco.container;

import io.github.hhoy.rceco.item.Wallet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

public class WalletContainer extends SimpleContainer {
    private final ItemStack stack;

    public WalletContainer(ItemStack stack, int size) {
        super(size);
        this.stack = stack;

        ItemContainerContents contents = stack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
        contents.copyInto(this.getItems());
    }

    @Override
    public void setChanged() {
        super.setChanged();
        this.stack.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(this.getItems()));
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return !(stack.getItem() instanceof Wallet) && stack.getItem().canFitInsideContainerItems();
    }
}
