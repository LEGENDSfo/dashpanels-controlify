package io.github.legendsfo.dashpanelscontrolify.mixin.accessor;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Invoker;

@Pseudo
@Mixin(targets = "moth.boxxed.panels.api.module.interaction.ModuleHoldInteractionManager", remap = false)
public interface ModuleHoldInteractionManagerAccessor {
    @Invoker(value = "isActive", remap = false)
    static boolean dashpanelsControlify$isActive() {
        throw new AssertionError();
    }

    @Invoker(value = "onMouseMove", remap = false)
    static boolean dashpanelsControlify$onMouseMove(double yaw, double pitch) {
        throw new AssertionError();
    }
}
