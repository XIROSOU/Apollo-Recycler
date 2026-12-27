package com.apollorecycler;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ApolloRecycler implements ModInitializer {
    public static final String MOD_ID = "apollo_recycler";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ApolloRecyclerConfig.load();
        MagnetHandler.register();
        ChannelJoinMessage.register();
        // Villager trades now use vanilla tradeable enchantments.

        LOGGER.info(
            "Apollo Recycler initialized. Auto-smelt: {}",
            ApolloRecyclerConfig.isAutoSmeltEnabled()
        );
    }
}
