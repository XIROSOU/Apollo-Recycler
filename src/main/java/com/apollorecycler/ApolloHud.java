package com.apollorecycler;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.enchantment.Enchantment;

public final class ApolloHud {

    private static final int PANEL_COLOR = 0x990B1018;
    private static final int TITLE_COLOR = 0xFF65D6FF;
    private static final int TEXT_COLOR = 0xFFE6EDF3;
    private static final int GOOD_COLOR = 0xFF70E090;
    private static final int BAD_COLOR = 0xFFFF7777;
    private static final int MUTED_COLOR = 0xFF9AA7B4;

    private ApolloHud() {
    }

    public static void register() {
        HudRenderCallback.EVENT.register(ApolloHud::render);
    }

    private static void render(
        DrawContext context,
        net.minecraft.client.render.RenderTickCounter tickCounter
    ) {
        if (!ApolloRecyclerConfig.isHudEnabled()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();

        if (client.player == null || client.world == null) {
            return;
        }

        List<HudLine> lines = new ArrayList<>();

        lines.add(new HudLine(
            Text.translatable("hud.apollo_recycler.title").getString(),
            TITLE_COLOR
        ));

        ItemStack stack = client.player.getMainHandStack();

        if (!stack.isEmpty() && stack.isDamageable()) {
            int max = stack.getMaxDamage();
            int damage = stack.getDamage();
            int remaining = Math.max(0, max - damage);
            int percent = max > 0 ? remaining * 100 / max : 0;

            lines.add(new HudLine(
                Text.translatable(
                    "hud.apollo_recycler.durability",
                    remaining,
                    max,
                    percent
                ).getString(),
                percent <= 10 ? BAD_COLOR : TEXT_COLOR
            ));
        }

        Registry<Enchantment> enchantments =
            client.world.getRegistryManager()
                .getOrThrow(RegistryKeys.ENCHANTMENT);

        int magnet = getLevel(enchantments, "magnet", stack);
        int extractor = getLevel(enchantments, "extractor", stack);
        int autoSmelt = getLevel(enchantments, "auto_smelt", stack);
        int durability = getLevel(enchantments, "durability", stack);
        int greed = getLevel(enchantments, "greed", stack);

        boolean hasApolloEnchantments =
            magnet > 0 || extractor > 0 || autoSmelt > 0
            || durability > 0 || greed > 0;

        if (magnet > 0) {
            int radius = switch (magnet) {
                case 1 -> 3;
                case 2 -> 5;
                case 3 -> 8;
                default -> 0;
            };
            lines.add(enchantmentLine(
                "magnet", magnet,
                Text.translatable(
                    "hud.apollo_recycler.magnet_bonus", radius
                ).getString()
            ));
        }

        if (extractor > 0) {
            int chance = extractor * 10;
            lines.add(enchantmentLine(
                "extractor", extractor,
                Text.translatable(
                    "hud.apollo_recycler.extractor_bonus", chance
                ).getString()
            ));
        }

        if (autoSmelt > 0) {
            lines.add(enchantmentLine(
                "auto_smelt", autoSmelt,
                Text.translatable(
                    "hud.apollo_recycler.enchantment_active"
                ).getString()
            ));
        }

        if (durability > 0) {
            int chance = durability * 5;
            lines.add(enchantmentLine(
                "durability", durability,
                Text.translatable(
                    "hud.apollo_recycler.durability_bonus", chance
                ).getString()
            ));
        }

        if (greed > 0) {
            int bonus = greed * 5;
            lines.add(enchantmentLine(
                "greed", greed,
                Text.translatable(
                    "hud.apollo_recycler.greed_bonus", bonus
                ).getString()
            ));
        }

        if (!hasApolloEnchantments) {
            lines.add(new HudLine(
                Text.translatable(
                    "hud.apollo_recycler.no_enchantments"
                ).getString(),
                MUTED_COLOR
            ));
        }

        lines.add(new HudLine(
            Text.translatable(
                "hud.apollo_recycler.auto_smelt",
                state(ApolloRecyclerConfig.isAutoSmeltEnabled())
            ).getString(),
            ApolloRecyclerConfig.isAutoSmeltEnabled()
                ? GOOD_COLOR : BAD_COLOR
        ));

        lines.add(new HudLine(
            Text.translatable(
                "hud.apollo_recycler.smelting",
                state(ApolloRecyclerConfig.isSmeltingEnabled())
            ).getString(),
            ApolloRecyclerConfig.isSmeltingEnabled()
                ? GOOD_COLOR : BAD_COLOR
        ));

        lines.add(new HudLine(
            Text.translatable(
                "hud.apollo_recycler.blasting",
                state(ApolloRecyclerConfig.isBlastingEnabled())
            ).getString(),
            ApolloRecyclerConfig.isBlastingEnabled()
                ? GOOD_COLOR : BAD_COLOR
        ));

        lines.add(new HudLine(
            Text.translatable(
                "hud.apollo_recycler.smoking",
                state(ApolloRecyclerConfig.isSmokingEnabled())
            ).getString(),
            ApolloRecyclerConfig.isSmokingEnabled()
                ? GOOD_COLOR : BAD_COLOR
        ));

        int padding = 5;
        int lineHeight = 10;
        int x = 6;
        int y = 6;

        int width = 0;

        for (HudLine line : lines) {
            width = Math.max(
                width,
                client.textRenderer.getWidth(line.text())
            );
        }

        int panelWidth = width + padding * 2;
        int panelHeight = lines.size() * lineHeight + padding * 2;

        context.fill(
            x, y,
            x + panelWidth,
            y + panelHeight,
            PANEL_COLOR
        );

        int textY = y + padding;

        for (HudLine line : lines) {
            context.drawTextWithShadow(
                client.textRenderer,
                line.text(),
                x + padding,
                textY,
                line.color()
            );

            textY += lineHeight;
        }
    }

    private static int getLevel(
        Registry<Enchantment> registry,
        String id,
        ItemStack stack
    ) {
        if (stack.isEmpty()) {
            return 0;
        }

        Identifier identifier =
            Identifier.of("apollo_recycler", id);

        return registry.getEntry(identifier)
            .map(entry -> EnchantmentHelper.getLevel(entry, stack))
            .orElse(0);
    }

    private static HudLine enchantmentLine(
        String id,
        int level,
        String bonus
    ) {
        String name = Text.translatable(
            "enchantment.apollo_recycler." + id
        ).getString();

        return new HudLine(
            name + " " + roman(level) + "  " + bonus,
            TEXT_COLOR
        );
    }

    private static String roman(int level) {
        return switch (level) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            default -> Integer.toString(level);
        };
    }

    private static String state(boolean enabled) {
        return Text.translatable(
            enabled
                ? "hud.apollo_recycler.on"
                : "hud.apollo_recycler.off"
        ).getString();
    }

    private record HudLine(String text, int color) {
    }
}
