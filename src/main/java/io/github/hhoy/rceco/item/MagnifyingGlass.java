package io.github.hhoy.rceco.item;

import io.github.hhoy.rceco.block.ModBlocks;
import io.github.hhoy.rceco.component.CoordinateComponent;
import io.github.hhoy.rceco.component.ModComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.PatchedDataComponentMap;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;

import java.util.List;


public class MagnifyingGlass extends Item {
    public MagnifyingGlass(Properties properties) {
        super(properties);
    }

    public void appendHoverText(ItemStack itemStack, TooltipContext context, List<Component> components, TooltipFlag flag) {
        components.add(Component.translatable("text.rceco.magnifying_glass_tooltip"));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (hand == InteractionHand.OFF_HAND && !level.isClientSide()) {
            ItemStack mainHand = player.getMainHandItem();
            if (mainHand.getItem() instanceof Money money) {
                if (mainHand.has(ModComponents.COORDINATES.get())) {
                    BlockPos pos = mainHand.get(ModComponents.COORDINATES.get());
                    assert pos != null;
                    player.sendSystemMessage(Component.literal("The printer of this money was at: " + pos.toShortString()));
                }
            }
        }

        // Return SUCCESS to swing the hand and consume the action
        return InteractionResultHolder.success(itemStack);
    }

}
