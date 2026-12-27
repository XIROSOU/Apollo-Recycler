package com.apollorecycler;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.AbstractCookingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class AutoSmeltHandler {

    private static final Identifier AUTO_SMELT_ID =
        Identifier.of(ApolloRecycler.MOD_ID, "auto_smelt");

    private AutoSmeltHandler() {
    }

    public static List<ItemStack> apply(
        ServerWorld world,
        ItemStack tool,
        List<ItemStack> originalDrops
    ) {
        if (!ApolloRecyclerConfig.isAutoSmeltEnabled()) {
            return originalDrops;
        }

        Registry<Enchantment> enchantments =
            world.getRegistryManager().getOrThrow(
                RegistryKeys.ENCHANTMENT
            );

        Optional<RegistryEntry.Reference<Enchantment>> autoSmelt =
            enchantments.getEntry(AUTO_SMELT_ID);

        Optional<RegistryEntry.Reference<Enchantment>> silkTouch =
            enchantments.getEntry(Enchantments.SILK_TOUCH.getValue());

        if (autoSmelt.isEmpty() || silkTouch.isEmpty()) {
            return originalDrops;
        }

        if (EnchantmentHelper.getLevel(silkTouch.get(), tool) > 0) {
            return originalDrops;
        }

        int level = EnchantmentHelper.getLevel(
            autoSmelt.get(), tool
        );

        if (level <= 0) {
            return originalDrops;
        }

        level = Math.min(level, 3);

        List<ItemStack> result = new ArrayList<>();

        for (ItemStack drop : originalDrops) {
            if (drop.isEmpty()) {
                continue;
            }

            try {
                result.addAll(smeltDrop(drop, world, level));
            } catch (Exception exception) {
                ApolloRecycler.LOGGER.error(
                    "Failed to auto-smelt drop: {}",
                    drop.getItem(),
                    exception
                );
                result.add(drop);
            }
        }

        return result;
    }

    private static List<ItemStack> smeltDrop(
        ItemStack input,
        ServerWorld world,
        int level
    ) {
        SingleStackRecipeInput recipeInput =
            new SingleStackRecipeInput(input.copy());

        ItemStack output = ItemStack.EMPTY;

        if (level >= 1 && ApolloRecyclerConfig.isSmeltingEnabled()) {
            output = getCookingOutput(
                RecipeType.SMELTING, recipeInput, world
            );
        }

        if (output.isEmpty()
            && level >= 2
            && ApolloRecyclerConfig.isBlastingEnabled()) {
            output = getCookingOutput(
                RecipeType.BLASTING, recipeInput, world
            );
        }

        if (output.isEmpty()
            && level >= 3
            && ApolloRecyclerConfig.isSmokingEnabled()) {
            output = getCookingOutput(
                RecipeType.SMOKING, recipeInput, world
            );
        }

        if (output.isEmpty()) {
            return List.of(input);
        }

        long totalCount = Math.multiplyExact(
            (long) input.getCount(),
            (long) output.getCount()
        );

        int maxPerStack = output.getMaxCount();

        if (maxPerStack <= 0) {
            return List.of(input);
        }

        List<ItemStack> result = new ArrayList<>();

        while (totalCount > 0) {
            int amount = (int) Math.min(
                totalCount, (long) maxPerStack
            );

            result.add(output.copyWithCount(amount));
            totalCount -= amount;
        }

        return result;
    }

    private static <T extends AbstractCookingRecipe> ItemStack getCookingOutput(
        RecipeType<T> type,
        SingleStackRecipeInput input,
        ServerWorld world
    ) {
        Optional<RecipeEntry<T>> match =
            world.getRecipeManager().getFirstMatch(
                type, input, world
            );

        return match.map(entry ->
            entry.value().craft(input, world.getRegistryManager())
        ).orElse(ItemStack.EMPTY);
    }
}
