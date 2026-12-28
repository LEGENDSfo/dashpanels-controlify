package io.github.legendsfo.dashpanelscontrolify;

import io.github.legendsfo.dashpanelscontrolify.mixin.accessor.ModuleHoldInteractionAccessor;
import io.github.legendsfo.dashpanelscontrolify.mixin.accessor.ModuleHoldInteractionManagerAccessor;
import net.neoforged.fml.ModList;
import org.lwjgl.glfw.GLFW;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class DashpanelsCompat {
    private static final Queue<Boolean> USE_CHANGES = new ConcurrentLinkedQueue<>();
    private static Object interactionAtTickStart;

    private DashpanelsCompat() {
    }

    public static boolean onControllerLook(double yaw, double pitch) {
        return isDashpanelsLoaded()
                && ModuleHoldInteractionManagerAccessor.dashpanelsControlify$getActive() != null
                && ControlifyCompat.isControllerInput()
                && ModuleHoldInteractionManagerAccessor.dashpanelsControlify$onMouseMove(yaw, pitch);
    }

    public static void queueControllerUseChange(boolean down) {
        USE_CHANGES.add(down);
    }

    public static void beginClientTick() {
        if (!isDashpanelsLoaded()) {
            USE_CHANGES.clear();
            interactionAtTickStart = null;
            return;
        }

        interactionAtTickStart = ModuleHoldInteractionManagerAccessor.dashpanelsControlify$getActive();
    }

    public static void processClientTick() {
        if (!isDashpanelsLoaded()) {
            USE_CHANGES.clear();
            interactionAtTickStart = null;
            return;
        }

        Boolean down;
        while ((down = USE_CHANGES.poll()) != null) {
            Object active = ModuleHoldInteractionManagerAccessor.dashpanelsControlify$getActive();
            if (down && active != null && active == interactionAtTickStart) {
                ((ModuleHoldInteractionAccessor) active).dashpanelsControlify$use(GLFW.GLFW_PRESS);
            } else if (!down && active != null) {
                ((ModuleHoldInteractionAccessor) active).dashpanelsControlify$use(GLFW.GLFW_RELEASE);
            }
        }
        interactionAtTickStart = null;
    }

    private static boolean isDashpanelsLoaded() {
        return ModList.get().isLoaded("dashpanels");
    }
}
