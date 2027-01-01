package io.github.hhoy.rceco.block.entity;

import io.github.hhoy.rceco.component.CoordinateComponent;
import io.github.hhoy.rceco.component.ModComponents;
import io.github.hhoy.rceco.exception.InvalidMoneyTypeExpection;
import io.github.hhoy.rceco.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class MoneyPrinterBlockEntity extends BlockEntity implements Container, WorldlyContainer {
    // private final BlockPos pos;
    public MoneyPrinterBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MONEY_PRINTER_BLOCKENTITY.get(),pos,state);
        //this.pos = pos;
    }

    private final NonNullList<ItemStack> items = NonNullList.withSize(
            2,
            ItemStack.EMPTY
    );

    @Override
    public int getContainerSize() {
        return 2;
    }

    @Override
    public boolean isEmpty() {
        return this.items.stream().allMatch(ItemStack::isEmpty);
    }

    @Override
    public ItemStack getItem(int slot) {
        return this.items.get(slot);
    }

    @Override
    public void setChanged() {
        super.setChanged();
    }

    // Remove the specified amount of items from the given slot, returning the stack that was just removed.
    // We defer to ContainerHelper here, which does this as expected for us.
    // However, we must call #setChanged manually.
    @Override
    public ItemStack removeItem(int slot, int amount) {
        ItemStack stack = ContainerHelper.removeItem(this.items, slot, amount);
        this.setChanged();
        return stack;
    }

    // Remove all items from the specified slot, returning the stack that was just removed.
    // We again defer to ContainerHelper here, and we again have to call #setChanged manually.
    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        ItemStack stack = ContainerHelper.takeItem(this.items, slot);
        this.setChanged();
        return stack;
    }

    // Set the given item stack in the given slot. Limit to the max stack size of the container first.
    @Override
    public void setItem(int slot, ItemStack stack) {
        stack.limitSize(this.getMaxStackSize(stack));
        this.items.set(slot, stack);
        this.setChanged();
    }

    // Whether the container is considered "still valid" for the given player. For example, chests and
    // similar blocks check if the player is still within a given distance of the block here.
    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    // Clear the internal storage, setting all slots to empty again.
    @Override
    public void clearContent() {
        items.clear();
        this.setChanged();
    }

    // Assume that slot 0 is our output and slots 1-8 are our inputs.
    // Further assume that we output to the top and take inputs from all other sides.
    private static final int[] OUTPUTS = new int[]{0};
    private static final int[] INPUTS = new int[]{1, 2, 3, 4, 5, 6, 7, 8};

    // Return an array of exposed slot indices based on the passed Direction.
    @Override
    public int[] getSlotsForFace(Direction side) {
        return new int[]{0, 1};
    }

    // Whether items can be placed through the given side at the given slot.
    // For our example, we return true only if we're not inputing from above and are in the index range [1, 8].
    @Override
    public boolean canPlaceItemThroughFace(int index, ItemStack itemStack, @Nullable Direction direction) {
        if (index==0) {
            return true;
        } else {
            return false;
        }
    }

    // Whether items can be taken from the given side and the given slot.
    // For our example, we return true only if we're pulling from above and from slot index 0.
    @Override
    public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) {
        if (index==1) {
            return true;
        } else {
            return false;
        }
    }

    public void convert(int value) throws InvalidMoneyTypeExpection {
        System.out.println("Money Printer Server Pos: " + this.getBlockPos() + " | Level: " + this.level);
        ItemStack input = items.get(0);
        if (input.is(Items.PAPER) && !input.isEmpty()) {
            Item out;
            switch (value) {
                case (1): {
                    out = ModItems.ONE_BILL.get();
                    break;
                }
                case (5): {
                    out = ModItems.FIVE_BILL.get();
                    break;
                }
                case (10): {
                    out = ModItems.TEN_BILL.get();
                    break;
                }
                case (20): {
                    out = ModItems.TWENTY_BILL.get();
                    break;
                }
                case (50): {
                    out = ModItems.FIFTY_BILL.get();
                    break;
                } default: {
                    throw new InvalidMoneyTypeExpection(String.format("%s is not a valid money type.",value));
                }
            }
            ItemStack currentOut = items.get(1);
            if (currentOut.getItem() == out) {
                if (currentOut.getCount() < currentOut.getMaxStackSize()) {
                    currentOut.grow(1);

                    //currentOut.set(DataComponents., CustomData.of(tag));                   input.shrink(1);
                    setChanged();
                }
            } else if (currentOut.isEmpty()) {
                ItemStack newStack = new ItemStack(out,1);
                newStack.set(ModComponents.COORDINATES.get(), this.getBlockPos());


                items.set(1,newStack);
                input.shrink(1);
                setChanged();
            }
        }
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);

        ContainerHelper.loadAllItems(tag, this.items, registries);
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);

        ContainerHelper.saveAllItems(tag,this.items,registries);

    }

}
