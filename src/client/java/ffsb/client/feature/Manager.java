package ffsb.client.feature;

import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;

import java.awt.image.renderable.RenderContext;
import java.util.ArrayList;
import java.util.List;

public class Manager {
    public static final List<Feature> FEATURES = new ArrayList<>();

    public static void register(Feature feature) {
        FEATURES.add(feature);
    }

    public static void tick() {
        for (Feature f : FEATURES) {
            if (f.isEnabled()) {
                f.onTick();
            }
        }
    }

    public static void onRender(LevelRenderContext ctx) {
        for (Feature f : FEATURES) {
            if (f.isEnabled()) {
                f.onRender(ctx);
            }
        }
    }
}
