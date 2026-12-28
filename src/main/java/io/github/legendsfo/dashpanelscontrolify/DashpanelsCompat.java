package io.github.legendsfo.dashpanelscontrolify;

import io.github.legendsfo.dashpanelscontrolify.mixin.accessor.ModuleHoldInteractionManagerAccessor;
import net.neoforged.fml.ModList;
import org.lwjgl.glfw.GLFW;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class DashpanelsCompat {
    private static final Queue<Boolean> USE_CHANGES = new ConcurrentLinkedQueue<>();
    private static boolean interactionAtTickStart;

    private DashpanelsCompat() {
    }

    public static boolean onControllerLook(double yaw, double pitch) {
        return isDashpanelsLoaded()
                && ModuleHoldInteractionManagerAccessor.dashpanelsControlify$isActive()
                && ControlifyCompat.isControllerInput()
                && ModuleHoldInteractionManagerAccessor.dashpanelsControlify$onMouseMove(yaw, pitch);
    }

    public static void queueControllerUseChange(boolean down) {
        USE_CHANGES.add(down);
    }

    public static void beginClientTick() {
        if (!isDashpanelsLoaded()) {
            USE_CHANGES.clear();
            interactionAtTickStart = false;
            return;
        }

        interactionAtTickStart = ModuleHoldInteractionManagerAccessor.dashpanelsControlify$isActive();
    }

    public static void processClientTick() {
        if (!isDashpanelsLoaded()) {
            USE_CHANGES.clear();
            interactionAtTickStart = false;
            return;
        }

        Boolean down;
        while ((down = USE_CHANGES.poll()) != null) {
            if (down && interactionAtTickStart) {
                callActiveInteractionUse(GLFW.GLFW_PRESS);
            } else if (!down && ModuleHoldInteractionManagerAccessor.dashpanelsControlify$isActive()) {
                callActiveInteractionUse(GLFW.GLFW_RELEASE);
            }
        }
        interactionAtTickStart = false;
    }

    private static void callActiveInteractionUse(int action) {
        try {
            Class<?> managerClass = Class.forName(
                    "moth.boxxed.panels.api.module.interaction.ModuleHoldInteractionManager",
                    false,
                    DashpanelsCompat.class.getClassLoader()
            );
            Field interactionsField = managerClass.getField("INTERACTIONS");
            Iterable<?> interactions = (Iterable<?>) interactionsField.get(null);
            Method isActive = null;
            Method use = null;

            for (Object interaction : interactions) {
                if (isActive == null) {
                    isActive = interaction.getClass().getMethod("isActive");
                    use = interaction.getClass().getMethod("use", int.class);
                }
                if (Boolean.TRUE.equals(isActive.invoke(interaction))) {
                    use.invoke(interaction, action);
                    return;
                }
            }
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to bridge Dashpanels hold interaction", exception);
        }
    }

    private static boolean isDashpanelsLoaded() {
        return ModList.get().isLoaded("dashpanels");
    }
}
