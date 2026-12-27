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

@Mixin(targets = "pro.mikey.justhammers.HammerItem", remap = false)
public abstract class HammerItemMixin {

    @Redirect(
        method = "findAndBreakNearBlocks",
        remap = false,
        at = @At(
            value = "INVOKE",
            target =
                "Lnet/minecraft/class_2248;method_9609(" +
                "Lnet/minecraft/class_2680;" +
                "Lnet/minecraft/class_3218;" +
                "Lnet/minecraft/class_2338;" +
                "Lnet/minecraft/class_2586;" +
                "Lnet/minecraft/class_1297;" +
                "Lnet/minecraft/class_1799;" +
                ")Ljava/util/List;",
            remap = false
        )
    )
    private List<ItemStack> apolloRecycler$processDrops(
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
