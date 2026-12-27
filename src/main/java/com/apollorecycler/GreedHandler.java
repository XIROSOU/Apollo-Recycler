package com.apollorecycler;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;

import java.util.Optional;

public final class GreedHandler {

    private static final Identifier GREED_ID =
        Identifier.of(ApolloRecycler.MOD_ID, "greed");

    private GreedHandler() {
    }

    public static int apply(
        ServerWorld world,
        ItemStack tool,
        int vanillaExperience
    ) {
        if (vanillaExperience <= 0 || tool.isEmpty()) {
            return vanillaExperience;
        }

        Registry<Enchantment> enchantments =
            world.getRegistryManager().getOrThrow(
                RegistryKeys.ENCHANTMENT
            );

        Optional<RegistryEntry.Reference<Enchantment>> greed =
            enchantments.getEntry(GREED_ID);

        if (greed.isEmpty()) {
            return vanillaExperience;
        }

        int level = EnchantmentHelper.getLevel(greed.get(), tool);

        if (level <= 0) {
            return vanillaExperience;
        }

        level = Math.min(level, 3);

        float bonus = vanillaExperience * level * 0.05F;
        int extra = (int) bonus;
        float fraction = bonus - extra;

        if (world.random.nextFloat() < fraction) {
            extra++;
        }

        return vanillaExperience + extra;
    }
}
