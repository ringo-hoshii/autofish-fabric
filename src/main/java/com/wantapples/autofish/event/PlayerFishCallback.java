// This one is AI generated (and the things that are using this interface, I don't remember where they were)

package com.wantapples.autofish.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public interface PlayerFishCallback {
    Event<PlayerFishCallback> EVENT = EventFactory.createArrayBacked(
            PlayerFishCallback.class,
            (listeners) -> (player, hook, caughtItems) -> {
                for (PlayerFishCallback listener : listeners) {
                    listener.onFishCaught(player, hook, caughtItems);
                }
            }
    );

    void onFishCaught(ServerPlayer player, FishingHook hook, List<ItemStack> caughtItems);
}
