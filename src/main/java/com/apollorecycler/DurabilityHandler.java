package com.apollorecycler;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

public final class DurabilityHandler {

    private static final Identifier DURABILITY_ID =
        Identifier.of(ApolloRecycler.MOD_ID, "durability");

    private DurabilityHandler() {
    }

    public static boolean shouldPreventDamage(
        ServerWorld world,
        ItemStack tool,
        LivingEntity entity,
        EquipmentSlot slot
    ) {
        if (slot != EquipmentSlot.MAINHAND) {
            return false;
        }

        if (!(entity instanceof ServerPlayerEntity player)) {
            return false;
        }

        if (player.isCreative()) {
            return false;
        }

        var enchantments = world.getRegistryManager()
            .getOrThrow(RegistryKeys.ENCHANTMENT);

        var durabilityEntry = enchantments
            .getEntry(DURABILITY_ID)
            .orElse(null);

        if (durabilityEntry == null) {
            return false;
        }

        int level = EnchantmentHelper.getLevel(
            durabilityEntry,
            tool
        );

        if (level <= 0) {
            return false;
        }

        float chance = Math.min(level, 3) * 0.05F;

        return world.random.nextFloat() < chance;
    }
}
