package io.github.hhoy.rceco.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;
import java.util.logging.Level;

public class Money extends Item {
    public final int value;

    public Money(Properties properties, int value) {
        super(properties);
        this.value = value;
    }

    public void appendHoverText(ItemStack itemStack, TooltipContext context, List<Component> components, TooltipFlag flag) {
        components.add(Component.translatable("text.rceco.money_tooltip",value));
    }


}
