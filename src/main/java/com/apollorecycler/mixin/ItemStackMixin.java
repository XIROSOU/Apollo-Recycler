package com.apollorecycler.mixin;

import com.apollorecycler.DurabilityHandler;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {

    @Inject(
        method = "damage(ILnet/minecraft/entity/LivingEntity;Lnet/minecraft/entity/EquipmentSlot;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void apolloRecycler$preventDurabilityDamage(
        int amount,
        LivingEntity entity,
        EquipmentSlot slot,
        CallbackInfo ci
    ) {
        if (!(entity.getWorld() instanceof ServerWorld world)) {
            return;
        }

        ItemStack tool = (ItemStack) (Object) this;

        if (DurabilityHandler.shouldPreventDamage(
            world,
            tool,
            entity,
            slot
        )) {
            ci.cancel();
        }
    }
}
