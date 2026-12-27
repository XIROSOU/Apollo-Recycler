package com.apollorecycler;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class ExtraDropHandler {

    private static final Identifier EXTRACTOR_ID =
        Identifier.of(ApolloRecycler.MOD_ID, "extractor");

    private ExtraDropHandler() {
    }

    public static List<ItemStack> apply(
        ServerWorld world,
        ItemStack tool,
        List<ItemStack> originalDrops
    ) {
        List<ItemStack> result = new ArrayList<>(originalDrops);

        Registry<Enchantment> enchantments =
            world.getRegistryManager().getOrThrow(
                RegistryKeys.ENCHANTMENT
            );

        Optional<RegistryEntry.Reference<Enchantment>> extractor =
            enchantments.getEntry(EXTRACTOR_ID);

        Optional<RegistryEntry.Reference<Enchantment>> silkTouch =
            enchantments.getEntry(
                Enchantments.SILK_TOUCH.getValue()
            );

        if (extractor.isEmpty() || silkTouch.isEmpty()) {
            return result;
        }

        if (EnchantmentHelper.getLevel(silkTouch.get(), tool) > 0) {
            return result;
        }

        int level = EnchantmentHelper.getLevel(
            extractor.get(),
            tool
        );

        if (level <= 0) {
            return result;
        }

        float chance = Math.min(level, 3) * 0.10F;

        if (world.random.nextFloat() >= chance) {
            return result;
        }

        List<ItemStack> candidates = originalDrops.stream()
            .filter(stack -> !stack.isEmpty())
            .toList();

        if (candidates.isEmpty()) {
            return result;
        }

        ItemStack selected = candidates.get(
            world.random.nextInt(candidates.size())
        );

        result.add(selected.copyWithCount(1));

        return result;
    }
}
