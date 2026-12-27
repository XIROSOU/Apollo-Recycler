package com.apollorecycler.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.ForgingScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ForgingScreenHandler.class)
public interface ForgingPlayerAccessor {

    @Accessor("player")
    PlayerEntity apolloRecycler$getPlayer();
}
