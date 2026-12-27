package com.apollorecycler;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class ApolloRecyclerClient implements ClientModInitializer {

    private static KeyBinding toggleAutoSmeltKey;
    private static KeyBinding toggleSmeltingKey;
    private static KeyBinding toggleBlastingKey;
    private static KeyBinding toggleSmokingKey;
    private static KeyBinding toggleHudKey;

    @Override
    public void onInitializeClient() {

        toggleAutoSmeltKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.apollo_recycler.toggle_auto_smelt",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_K,
                "category.apollo_recycler"
            )
        );

        toggleSmeltingKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.apollo_recycler.toggle_smelting",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_J,
                "category.apollo_recycler"
            )
        );

        toggleBlastingKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.apollo_recycler.toggle_blasting",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_L,
                "category.apollo_recycler"
            )
        );

        toggleSmokingKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.apollo_recycler.toggle_smoking",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_SEMICOLON,
                "category.apollo_recycler"
            )
        );

        toggleHudKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.apollo_recycler.toggle_hud",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "category.apollo_recycler"
            )
        );

        ApolloHud.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            while (toggleHudKey.wasPressed()) {
                boolean enabled = !ApolloRecyclerConfig.isHudEnabled();
                ApolloRecyclerConfig.setHudEnabled(enabled);

                sendStatus(
                    client,
                    enabled
                        ? "message.apollo_recycler.hud_enabled"
                        : "message.apollo_recycler.hud_disabled"
                );
            }


            while (toggleAutoSmeltKey.wasPressed()) {
                boolean enabled =
                    ApolloRecyclerConfig.toggleAutoSmelt();

                sendStatus(client, enabled
                    ? "message.apollo_recycler.enabled"
                    : "message.apollo_recycler.disabled");
            }

            while (toggleSmeltingKey.wasPressed()) {
                boolean enabled =
                    !ApolloRecyclerConfig.isSmeltingEnabled();

                ApolloRecyclerConfig.setSmeltingEnabled(enabled);

                sendStatus(client, enabled
                    ? "message.apollo_recycler.smelting_enabled"
                    : "message.apollo_recycler.smelting_disabled");
            }

            while (toggleBlastingKey.wasPressed()) {
                boolean enabled =
                    !ApolloRecyclerConfig.isBlastingEnabled();

                ApolloRecyclerConfig.setBlastingEnabled(enabled);

                sendStatus(client, enabled
                    ? "message.apollo_recycler.blasting_enabled"
                    : "message.apollo_recycler.blasting_disabled");
            }

            while (toggleSmokingKey.wasPressed()) {
                boolean enabled =
                    !ApolloRecyclerConfig.isSmokingEnabled();

                ApolloRecyclerConfig.setSmokingEnabled(enabled);

                sendStatus(client, enabled
                    ? "message.apollo_recycler.smoking_enabled"
                    : "message.apollo_recycler.smoking_disabled");
            }
        });
    }

    private static void sendStatus(
        net.minecraft.client.MinecraftClient client,
        String translationKey
    ) {
        if (client.player != null) {
            client.player.sendMessage(
                Text.translatable(translationKey),
                true
            );
        }
    }
}
