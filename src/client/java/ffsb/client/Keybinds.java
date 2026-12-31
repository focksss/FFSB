package ffsb.client;

import com.mojang.blaze3d.platform.InputConstants;
import ffsb.client.feature.features.Autoclicker;
import ffsb.client.feature.features.Freelook;
import ffsb.client.feature.features.TriggerBot;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import javax.swing.text.JTextComponent;

public class Keybinds {
    public static KeyMapping.Category category = KeyMapping.Category.register(Identifier.withDefaultNamespace("controls"));
    public static KeyMapping toggleFreelook;
    public static KeyMapping autoclickHold;
    public static KeyMapping triggerbotToggle;
    public static KeyMapping autoclickRun;


    public static void register() {
        toggleFreelook = KeyMappingHelper.registerKeyMapping(new KeyMapping("Toggle Freelook", 0, category));
        autoclickHold = KeyMappingHelper.registerKeyMapping(new KeyMapping("Run Autoclicker", 0, category));
        triggerbotToggle = KeyMappingHelper.registerKeyMapping(new KeyMapping("Toggle Triggerbot", 0, category));
        autoclickRun = KeyMappingHelper.registerKeyMapping(new KeyMapping("Run autoclicker", 0, category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleFreelook.consumeClick()) {
                Freelook.INSTANCE.toggle();
            }
            while (autoclickHold.isDown()) {
                Autoclicker.INSTANCE.held = true;
            }
            while (triggerbotToggle.consumeClick()) {
                TriggerBot.INSTANCE.toggle();
            }
            while (autoclickRun.consumeClick()) {
                Autoclicker.INSTANCE.autoclick();
            }
        });
    }
}
