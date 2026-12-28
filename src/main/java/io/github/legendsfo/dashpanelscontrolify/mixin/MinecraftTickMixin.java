package io.github.legendsfo.dashpanelscontrolify.mixin;

import io.github.legendsfo.dashpanelscontrolify.DashpanelsCompat;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftTickMixin {
    @Inject(method = "tick()V", at = @At("HEAD"))
    private void dashpanelsControlify$captureInteraction(CallbackInfo callback) {
        DashpanelsCompat.beginClientTick();
    }

    @Inject(method = "tick()V", at = @At("TAIL"))
    private void dashpanelsControlify$applyUseChanges(CallbackInfo callback) {
        DashpanelsCompat.processClientTick();
    }
}
