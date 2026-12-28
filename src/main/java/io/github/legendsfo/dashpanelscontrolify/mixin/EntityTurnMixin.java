package io.github.legendsfo.dashpanelscontrolify.mixin;

import io.github.legendsfo.dashpanelscontrolify.DashpanelsCompat;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityTurnMixin {
    @Inject(method = "turn(DD)V", at = @At("HEAD"), cancellable = true)
    private void dashpanelsControlify$redirectControllerLook(double yaw, double pitch, CallbackInfo callback) {
        if ((Object) this instanceof LocalPlayer && DashpanelsCompat.onControllerLook(yaw, pitch)) {
            callback.cancel();
        }
    }
}
