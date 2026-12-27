package com.apollorecycler;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.ItemEntity;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public final class MagnetHandler {

    private static final Identifier MAGNET_ID =
        Identifier.of(ApolloRecycler.MOD_ID, "magnet");

    private static final double ACCELERATION = 0.10;
    private static final double MAX_SPEED = 0.45;

    private MagnetHandler() {
    }

    public static void register() {
        ServerTickEvents.END_WORLD_TICK.register(
            MagnetHandler::onEndWorldTick
        );
    }

    private static void onEndWorldTick(ServerWorld world) {
        var enchantments = world.getRegistryManager()
            .getOrThrow(RegistryKeys.ENCHANTMENT);

        var magnetEntry = enchantments
            .getEntry(MAGNET_ID)
            .orElse(null);

        if (magnetEntry == null) {
            return;
        }

        Set<ItemEntity> processed =
            Collections.newSetFromMap(new IdentityHashMap<>());

        for (ServerPlayerEntity player : world.getPlayers()) {

            int level = EnchantmentHelper.getLevel(
                magnetEntry,
                player.getMainHandStack()
            );

            if (level <= 0) {
                continue;
            }

            double radius = switch (Math.min(level, 3)) {
                case 1 -> 3.0;
                case 2 -> 5.0;
                default -> 8.0;
            };

            Box searchBox = player.getBoundingBox().expand(radius);

            for (ItemEntity item : world.getEntitiesByClass(
                ItemEntity.class,
                searchBox,
                entity -> !entity.isRemoved()
            )) {

                if (!processed.add(item)) {
                    continue;
                }

                Vec3d target = player.getPos().add(
                    0.0,
                    player.getHeight() * 0.5,
                    0.0
                );

                Vec3d difference = target.subtract(item.getPos());

                double distanceSquared = difference.lengthSquared();

                if (distanceSquared < 0.25 ||
                    distanceSquared > radius * radius) {
                    continue;
                }

                Vec3d direction = difference.normalize();

                Vec3d velocity = item.getVelocity()
                    .multiply(0.80)
                    .add(direction.multiply(ACCELERATION));

                if (velocity.lengthSquared() > MAX_SPEED * MAX_SPEED) {
                    velocity = velocity.normalize().multiply(MAX_SPEED);
                }

                item.setVelocity(velocity);
            }
        }
    }
}
