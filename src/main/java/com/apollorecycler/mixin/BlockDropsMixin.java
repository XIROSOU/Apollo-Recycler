package com.apollorecycler.mixin;

import com.apollorecycler.AutoSmeltHandler;
import com.apollorecycler.ExtraDropHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;

@Mixin(Block.class)
public abstract class BlockDropsMixin {

    @Redirect(
        method = "dropStacks(Lnet/minecraft/block/BlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/entity/BlockEntity;Lnet/minecraft/entity/Entity;Lnet/minecraft/item/ItemStack;)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/block/Block;getDroppedStacks(Lnet/minecraft/block/BlockState;Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/entity/BlockEntity;Lnet/minecraft/entity/Entity;Lnet/minecraft/item/ItemStack;)Ljava/util/List;"
        )
    )
    private static List<ItemStack> apolloRecycler$processDrops(
        BlockState state,
        ServerWorld world,
        BlockPos pos,
        BlockEntity blockEntity,
        Entity entity,
        ItemStack tool
    ) {
        List<ItemStack> drops = Block.getDroppedStacks(
            state, world, pos, blockEntity, entity, tool
        );

        drops = ExtraDropHandler.apply(world, tool, drops);

        return AutoSmeltHandler.apply(world, tool, drops);
    }
}
