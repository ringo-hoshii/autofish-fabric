// Some part of this Mixin were AI generated

package com.wantapples.autofish.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.wantapples.autofish.event.PlayerFishCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(FishingHook.class)
public abstract class FishingHookMixin {
    @Shadow
    private boolean biting;

    @Shadow
    public abstract @Nullable Player getPlayerOwner();

    @Inject(method = "onSyncedDataUpdated", at = @At(value = "TAIL"))
    private void autoCatch(EntityDataAccessor<?> accessor, CallbackInfo ci) {
        FishingHook self = (FishingHook) (Object) this;
        Minecraft client = Minecraft.getInstance();
        if (!self.level().isClientSide() && client.hasSingleplayerServer()) {
            assert client.getSingleplayerServer() != null;
            client.getSingleplayerServer().getPlayerList().broadcastSystemMessage(Component.translatable("commands.autofish.misc.whyalone"), false);
            return;
        }
        assert client.player != null;
        client.player.sendSystemMessage(Component.translatable("commands.autofish.misc.mixinfired"));
        if (this.biting && client.player != null && this.getPlayerOwner() == client.player) {
            KeyMapping.click(client.options.keyUse.getDefaultKey());
        }
    }

//    @Inject(method = "onSyncedDataUpdated", at = @At("HEAD"))
//    private void test(EntityDataAccessor<?> accessor, CallbackInfo ci) {
//        Minecraft client = Minecraft.getInstance();
//        client.player.sendSystemMessage(Component.literal("Mixin fired [test()]"));
//    }

    @Inject(
        method = "retrieve",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/storage/loot/LootTable;getRandomItems(Lnet/minecraft/world/level/storage/loot/LootParams;)Lit/unimi/dsi/fastutil/objects/ObjectArrayList;",
            shift = At.Shift.BY,
            by = 2
        )
    )

    // I'm pretty sure this part was AI generated
    private void onCatchLootGenerate(ItemStack rod, CallbackInfoReturnable<Integer> cir, @Local List<ItemStack> caughtItems) {
        if (this.getPlayerOwner() instanceof ServerPlayer serverPlayer && !caughtItems.isEmpty()) {
            PlayerFishCallback.EVENT.invoker().onFishCaught(
                serverPlayer,
                (FishingHook) (Object) this,
                List.copyOf(caughtItems)
            );
        }
    }

}
