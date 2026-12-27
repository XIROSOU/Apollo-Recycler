package com.apollorecycler.mixin;

import com.apollorecycler.GreedHandler;
import net.minecraft.block.Block;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Block.class)
public abstract class BlockExperienceMixin {

    @Redirect(
        method = "dropExperienceWhenMined",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/enchantment/EnchantmentHelper;getBlockExperience(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/item/ItemStack;I)I"
        )
    )
    private int apolloRecycler$applyGreed(
        ServerWorld world,
        ItemStack tool,
        int baseExperience
    ) {
        int vanillaExperience =
            EnchantmentHelper.getBlockExperience(
                world, tool, baseExperience
            );

        return GreedHandler.apply(
            world, tool, vanillaExperience
        );
    }
}
