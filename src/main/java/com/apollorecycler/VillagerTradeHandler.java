package com.apollorecycler;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentLevelEntry;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOffers;
import net.minecraft.village.TradedItem;
import net.minecraft.village.VillagerProfession;
import net.minecraft.entity.Entity;

public final class VillagerTradeHandler {

    private static final String MOD_ID = "apollo_recycler";

    private VillagerTradeHandler() {}

    public static void register() {
        // NOVICE
        addTrade(1, "magnet", 1, 12);
        addTrade(1, "durability", 1, 12);

        // APPRENTICE
        addTrade(2, "extractor", 1, 14);
        addTrade(2, "extractor", 2, 24);

        // JOURNEYMAN
        addTrade(3, "auto_smelt", 1, 16);
        addTrade(3, "auto_smelt", 2, 26);

        // EXPERT
        addTrade(4, "magnet", 2, 20);
        addTrade(4, "magnet", 3, 32);
        addTrade(4, "durability", 2, 22);
        addTrade(4, "durability", 3, 34);

        // MASTER
        addTrade(5, "extractor", 3, 36);
        addTrade(5, "auto_smelt", 3, 40);

        ApolloRecycler.LOGGER.info(
            "Apollo Recycler librarian trades registered."
        );
    }

    private static void addTrade(
        int villagerLevel,
        String enchantmentId,
        int enchantmentLevel,
        int emeraldPrice
    ) {
        TradeOfferHelper.registerVillagerOffers(
            VillagerProfession.LIBRARIAN,
            villagerLevel,
            factories -> factories.add(createTrade(
                enchantmentId,
                enchantmentLevel,
                emeraldPrice
            ))
        );
    }

    private static TradeOffers.Factory createTrade(
        String enchantmentId,
        int enchantmentLevel,
        int emeraldPrice
    ) {
        return (Entity entity, Random random) -> {
            var registry = entity.getWorld()
                .getRegistryManager()
                .getOrThrow(RegistryKeys.ENCHANTMENT);

            Identifier id = Identifier.of(MOD_ID, enchantmentId);

            RegistryEntry<Enchantment> enchantment = registry
                .getEntry(id)
                .orElseThrow(() -> new IllegalStateException(
                    "Missing Apollo Recycler enchantment: " + id
                ));

            var book = EnchantmentHelper.getEnchantedBookWith(
                new EnchantmentLevelEntry(
                    enchantment,
                    enchantmentLevel
                )
            );

            return new TradeOffer(
                new TradedItem(Items.EMERALD, emeraldPrice),
                book,
                12,
                1,
                0.05f
            );
        };
    }
}
