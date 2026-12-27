package com.apollorecycler;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ApolloRecyclerConfig {

    private static final Gson GSON =
        new GsonBuilder().setPrettyPrinting().create();

    private static final Path CONFIG_PATH =
        FabricLoader.getInstance()
            .getConfigDir()
            .resolve("apollo-recycler.json");

    private static boolean autoSmeltEnabled = true;
    private static boolean smeltingEnabled = true;
    private static boolean blastingEnabled = true;
    private static boolean smokingEnabled = true;
    private static boolean hudEnabled = true;

    private ApolloRecyclerConfig() {
    }

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) {
            save();
            return;
        }

        try {
            String json = Files.readString(CONFIG_PATH);
            ConfigData data = GSON.fromJson(json, ConfigData.class);

            if (data != null) {
                autoSmeltEnabled = data.autoSmeltEnabled;
                smeltingEnabled = data.smeltingEnabled;
                blastingEnabled = data.blastingEnabled;
                smokingEnabled = data.smokingEnabled;
                hudEnabled = data.hudEnabled;
            }
        } catch (IOException | JsonParseException e) {
            ApolloRecycler.LOGGER.error(
                "Cannot read Apollo Recycler config. Using defaults.",
                e
            );
        }
    }

    private static void save() {
        ConfigData data = new ConfigData();

        data.autoSmeltEnabled = autoSmeltEnabled;
        data.smeltingEnabled = smeltingEnabled;
        data.blastingEnabled = blastingEnabled;
        data.smokingEnabled = smokingEnabled;
        data.hudEnabled = hudEnabled;

        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(data));
        } catch (IOException e) {
            ApolloRecycler.LOGGER.error(
                "Cannot save Apollo Recycler config.",
                e
            );
        }
    }

    public static boolean toggleAutoSmelt() {
        setAutoSmeltEnabled(!autoSmeltEnabled);
        return autoSmeltEnabled;
    }

    public static void setAutoSmeltEnabled(boolean enabled) {
        if (autoSmeltEnabled == enabled) {
            return;
        }

        autoSmeltEnabled = enabled;
        save();

        ApolloRecycler.LOGGER.info(
            "Auto-smelt toggled: {}",
            autoSmeltEnabled
        );
    }

    public static boolean isAutoSmeltEnabled() {
        return autoSmeltEnabled;
    }

    public static boolean isSmeltingEnabled() {
        return smeltingEnabled;
    }

    public static boolean isBlastingEnabled() {
        return blastingEnabled;
    }

    public static boolean isSmokingEnabled() {
        return smokingEnabled;
    }

    public static void setSmeltingEnabled(boolean enabled) {
        if (smeltingEnabled != enabled) {
            smeltingEnabled = enabled;
            save();
        }
    }

    public static void setBlastingEnabled(boolean enabled) {
        if (blastingEnabled != enabled) {
            blastingEnabled = enabled;
            save();
        }
    }

    public static void setSmokingEnabled(boolean enabled) {
        if (smokingEnabled != enabled) {
            smokingEnabled = enabled;
            save();
        }
    }

    public static boolean isHudEnabled() {
        return hudEnabled;
    }

    public static void setHudEnabled(boolean enabled) {
        if (hudEnabled != enabled) {
            hudEnabled = enabled;
            save();
        }
    }

    private static final class ConfigData {
        private boolean autoSmeltEnabled = true;
        private boolean smeltingEnabled = true;
        private boolean blastingEnabled = true;
        private boolean smokingEnabled = true;
        private boolean hudEnabled = true;
    }
}
