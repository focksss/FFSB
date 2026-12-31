package ffsb.client.feature.features;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import ffsb.client.config.ConfigManager;
import ffsb.client.feature.Feature;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

import static ffsb.client.FFSBClient.MC;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class TriggerBot extends Feature {
    public static TriggerBot INSTANCE = new TriggerBot();

    private Entity lastHit = null;

    public TriggerBot() { super("triggerbot", "tb"); }

    @Override
    public void onTick() {
        LocalPlayer player = MC.player;
        Entity cam = MC.getCameraEntity();
        if (player == null || cam == null) return;
        HitResult res = player.raycastHitResult(0.0F, cam);
        if (!(res instanceof EntityHitResult entityResult)) return;
        // Entity hovering = entityResult.getEntity();
        if (MC.gameMode != null && res.getLocation().distanceTo(player.getEyePosition()) < player.getAttributeValue(Attributes.ENTITY_INTERACTION_RANGE)) {
            Autoclicker.INSTANCE.autoclick(6.0F);
        }
    }

    @Override
    public LiteralArgumentBuilder<FabricClientCommandSource> buildCommand(String commandRoot) {
        return literal(commandRoot)
                .then(literal("toggle")
                        .executes(ctx -> {
                            toggle();
                            ctx.getSource().sendFeedback(Component.literal("Triggerbot: " + (enabled ? "ON" : "OFF")));
                            ConfigManager.get().triggerBotEnabled = enabled;
                            ConfigManager.save();
                            return 1;
                        })
                );
    }
}
