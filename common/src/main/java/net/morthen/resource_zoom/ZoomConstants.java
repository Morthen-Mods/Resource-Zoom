package net.morthen.resource_zoom;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class ZoomConstants {
    public static final String MOD_ID = "resource_zoom";
    public static final String MOD_NAME = "Resource Zoom";

    public static final KeyMapping.Category CATEGORY = new KeyMapping.Category(Identifier.fromNamespaceAndPath(MOD_ID, "controls"));
    public static final KeyMapping ZOOM = new KeyMapping("key.resource_zoom.zoom", InputConstants.KEY_Y, CATEGORY);

    private static final Minecraft client = Minecraft.getInstance();

    private static final Double defaultZoom = 3.0;
    private static Double currentLevel = defaultZoom;
    private static Double defaultSens;

    public static float changeFov(float fov) {
        OptionInstance<Double> mouseSens = client.options.sensitivity();

        if (!ZOOM.isDown()) {
            currentLevel = defaultZoom;

            if (defaultSens != null) {
                mouseSens.set(defaultSens);
                defaultSens = null;
            }

            return fov;
        }

        if (defaultSens == null) {
            defaultSens = mouseSens.get();
        }

        double fovSense = (defaultSens * (1.0 / currentLevel));
        mouseSens.set(fovSense);

        return (float) (fov / currentLevel);
    }

    public static void onMouseScroll(double amount) {
        if (!ZOOM.isDown()) return;

        if (currentLevel == null) currentLevel = defaultZoom;

        if (amount > 0) currentLevel *= 1.1;
        else if (amount < 0) currentLevel *= 0.9;

        currentLevel = Mth.clamp(currentLevel, 1, 50);
    }
}
