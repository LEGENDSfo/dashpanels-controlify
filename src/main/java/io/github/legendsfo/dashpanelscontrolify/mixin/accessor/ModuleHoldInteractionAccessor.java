package io.github.legendsfo.dashpanelscontrolify.mixin.accessor;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Invoker;

@Pseudo
@Mixin(targets = "moth.boxxed.panels.api.module.interaction.ModuleHoldInteraction", remap = false)
public interface ModuleHoldInteractionAccessor {
    @Invoker(value = "use", remap = false)
    boolean dashpanelsControlify$use(int action);
}
