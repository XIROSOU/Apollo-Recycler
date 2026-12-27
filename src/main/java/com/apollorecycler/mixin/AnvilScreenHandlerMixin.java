package com.apollorecycler.mixin;

import net.minecraft.screen.AnvilScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(AnvilScreenHandler.class)
public abstract class AnvilScreenHandlerMixin {

    @ModifyConstant(
        method = "updateResult",
        constant = @Constant(intValue = 40, ordinal = 2),
        require = 1
    )
    private int apolloRecycler$removeAnvilLimit(int original) {
        return Integer.MAX_VALUE;
    }
}
