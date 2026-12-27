package com.apollorecycler;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.text.Text;
import net.minecraft.text.ClickEvent;
import net.minecraft.util.Formatting;

import java.net.URI;

public final class ChannelJoinMessage {

    private static final URI CHANNEL_URI =
        URI.create("https://t.me/XIROSOU");

    private ChannelJoinMessage() {
    }

    public static void register() {
        ServerPlayConnectionEvents.JOIN.register(
            (handler, sender, server) -> {

                Text channelLink = Text.literal("t.me/XIROSOU")
                    .styled(style -> style
                        .withColor(Formatting.AQUA)
                        .withUnderline(true)
                        .withClickEvent(
                            new ClickEvent.OpenUrl(CHANNEL_URI)
                        )
                    );

                Text message = Text.literal("[ XIROSOU ] ")
                    .formatted(Formatting.GOLD, Formatting.BOLD)
                    .append(
                        Text.translatable(
                            "message.apollo_recycler.channel"
                        ).formatted(Formatting.GRAY)
                    )
                    .append(channelLink);

                handler.player.sendMessage(message, false);
            }
        );
    }
}
