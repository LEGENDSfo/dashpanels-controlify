package io.github.legendsfo.dashpanelscontrolify.mixin;

import io.github.legendsfo.dashpanelscontrolify.DashpanelsCompat;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "dev.isxander.controlify.bindings.output.KeyMappingEmulationOutput", remap = false)
public abstract class KeyMappingEmulationOutputMixin {
    @Shadow(remap = false)
    @Final
    private KeyMapping keyMapping;

    @Inject(method = "push", at = @At("TAIL"), remap = false)
    private void dashpanelsControlify$queueUseChanges(CallbackInfo callback) {
        if (this.keyMapping == Minecraft.getInstance().options.keyUse) {
            DashpanelsCompat.queueControllerUseChange(this.keyMapping.isDown());
        }
    }
}
