package me.sevend.events;

import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.protocol.Packet;
import com.hypixel.hytale.protocol.packets.interaction.SyncInteractionChain;
import com.hypixel.hytale.protocol.packets.interaction.SyncInteractionChains;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.server.core.auth.PlayerAuthentication;
import com.hypixel.hytale.server.core.entity.ExplosionConfig;
import com.hypixel.hytale.server.core.entity.ExplosionUtils;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.io.PacketHandler;
import com.hypixel.hytale.server.core.io.adapter.PacketWatcher;
import com.hypixel.hytale.server.core.modules.entity.damage.Damage;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import me.sevend.config.AppConfig;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class PacketListener implements PacketWatcher {

    @Override
    public void accept(PacketHandler packetHandler, Packet packet) {
        // Only handle SyncInteractionChains packets (ID 290)
        if (packet.getId() != 290) return;

        SyncInteractionChains interactionChains = (SyncInteractionChains) packet;
        SyncInteractionChain[] updates = interactionChains.updates;

        for (SyncInteractionChain item : updates) {
            PlayerAuthentication playerAuth = packetHandler.getAuth();
            UUID playerUUID = playerAuth.getUuid();

            InteractionType interactionType = item.interactionType;
            if (interactionType == InteractionType.Primary || interactionType == InteractionType.Secondary) {
                PlayerRef playerRef = Universe.get().getPlayer(playerUUID);
                if (playerRef != null) {
                    CompletableFuture.runAsync(() -> {
                        ExplosionUtils.performExplosion(
                                new Damage.EntitySource(playerRef.getReference()),
                                new Vector3d(0, 0, 0),
                                new ExplosionConfig(),
                                playerRef.getReference(),
                                null,
                                Universe.get().getWorld(playerRef.getWorldUuid()).getChunkStore().getStore());
                    }, Universe.get().getWorld(playerRef.getWorldUuid()));
                }
            }
        }
    }
}