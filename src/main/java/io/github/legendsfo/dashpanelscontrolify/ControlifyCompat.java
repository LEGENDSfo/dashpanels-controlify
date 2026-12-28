package io.github.legendsfo.dashpanelscontrolify;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.ModList;
import org.slf4j.Logger;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

final class ControlifyCompat {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String API_CLASS = "dev.isxander.controlify.api.ControlifyApi";
    private static volatile ApiMethods apiMethods;
    private static volatile boolean apiUnavailable;

    private ControlifyCompat() {
    }

    static boolean isControllerInput() {
        if (!ModList.get().isLoaded("controlify")) {
            return false;
        }
        if (apiUnavailable) {
            return false;
        }

        try {
            ApiMethods methods = apiMethods();
            Object api = methods.getApi().invoke(null);
            Object inputMode = methods.currentInputMode().invoke(api);
            return Boolean.TRUE.equals(methods.isController().invoke(inputMode));
        } catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException |
                 InvocationTargetException exception) {
            apiUnavailable = true;
            LOGGER.error("Unable to read Controlify's input mode; Dashpanels controller bridging is disabled", exception);
            return false;
        }
    }

    private static ApiMethods apiMethods() throws ClassNotFoundException, NoSuchMethodException {
        ApiMethods methods = apiMethods;
        if (methods != null) {
            return methods;
        }

        synchronized (ControlifyCompat.class) {
            methods = apiMethods;
            if (methods == null) {
                ClassLoader classLoader = ControlifyCompat.class.getClassLoader();
                Class<?> apiClass = Class.forName(API_CLASS, false, classLoader);
                Class<?> inputModeClass = Class.forName("dev.isxander.controlify.InputMode", false, classLoader);
                methods = new ApiMethods(
                        apiClass.getMethod("get"),
                        apiClass.getMethod("currentInputMode"),
                        inputModeClass.getMethod("isController")
                );
                apiMethods = methods;
            }
        }
        return methods;
    }

    private record ApiMethods(Method getApi, Method currentInputMode, Method isController) {
    }
}
