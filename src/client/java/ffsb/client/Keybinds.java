package ffsb.client;

import com.mojang.blaze3d.platform.InputConstants;
import ffsb.client.feature.features.Autoclicker;
import ffsb.client.feature.features.Freelook;
import ffsb.client.feature.features.TriggerBot;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class Keybinds {
    public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("ffsb", "controls")
    );

    public static KeyMapping toggleFreelook;
    public static KeyMapping triggerbotToggle;
    public static KeyMapping autoclickToggle;
    public static KeyMapping autoclickRun;

    public static void register() {
        toggleFreelook = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("Toggle freelook", InputConstants.UNKNOWN.getValue(), CATEGORY)
        );
        triggerbotToggle = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("Toggle triggerbot", InputConstants.UNKNOWN.getValue(), CATEGORY)
        );
        autoclickToggle = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("Toggle autoclicker", InputConstants.UNKNOWN.getValue(), CATEGORY)
        );
        autoclickRun = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("Run autoclicker", InputConstants.UNKNOWN.getValue(), CATEGORY)
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleFreelook.consumeClick()) {
                Freelook.INSTANCE.toggle();
            }

            while (triggerbotToggle.consumeClick()) {
                TriggerBot.INSTANCE.toggle();
            }

            while (autoclickToggle.consumeClick()) {
                Autoclicker.INSTANCE.toggle();
            }

            boolean runDown = autoclickRun.isDown();
            Autoclicker.INSTANCE.held = runDown;
            if (Autoclicker.INSTANCE.isEnabled() && runDown) {
                Autoclicker.INSTANCE.clearAttackKeyState();
            }
        });
    }
}
