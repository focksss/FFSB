package ffsb.client.feature.features;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import ffsb.client.config.Config;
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
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class Autoclicker extends Feature {
    public static Autoclicker INSTANCE = new Autoclicker();

    public float avgCps = 10.0F;
    public float randomizationFactor = 0.1F;

    public boolean held = false;

    private long lastHitTime = System.currentTimeMillis();

    public Autoclicker() { super("autoclick", "ac"); }

    @Override
    public void onTick() {
        if (!held) return;
        autoclick(avgCps);
        held = false;
    }

    public void autoclick(float cps) {
        long time = System.currentTimeMillis();
        float interval = 1000.0F / cps;
        if (time < lastHitTime + interval * (1.0 + ((2.0 * Math.random()) - 1.0) * randomizationFactor)) return;
        LocalPlayer player = MC.player;
        if (player == null) return;
        if (MC.gameMode != null) {
            lastHitTime = time;
            KeyMapping.click(MC.options.keyAttack.getDefaultKey());
        }
    }

    public void autoclick() {
      autoclick(avgCps);
    }

    private float distributionFunction(float a) {
        return (float) Math.exp(-(a*a));
    }

    @Override
    public LiteralArgumentBuilder<FabricClientCommandSource> buildCommand(String commandRoot) {
        return literal(commandRoot)
                .then(literal("toggle")
                        .executes(ctx -> {
                            toggle();
                            ctx.getSource().sendFeedback(Component.literal("Triggerbot: " + (enabled ? "ON" : "OFF")));
                            ConfigManager.get().autoclickerEnabled = enabled;
                            ConfigManager.save();
                            return 1;
                        })
                ).then(literal("avgCps")
                        .then(argument("avgCps", FloatArgumentType.floatArg())
                                .executes(ctx -> {
                                    avgCps = FloatArgumentType.getFloat(ctx, "avgCps");
                                    ctx.getSource().sendFeedback(Component.literal("Autoclicker average cps set to: " + avgCps));
                                    ConfigManager.get().autoClickerAvgCps = avgCps;
                                    ConfigManager.save();
                                    return 1;
                                })
                        )
                ).then(literal("randomization")
                        .then(argument("randomization", FloatArgumentType.floatArg())
                                .executes(ctx -> {
                                    randomizationFactor = FloatArgumentType.getFloat(ctx, "randomization");
                                    ctx.getSource().sendFeedback(Component.literal("Autoclicker randomization factor set to: " + randomizationFactor));
                                    ConfigManager.get().autoclickerRandomizationFactor = randomizationFactor;
                                    ConfigManager.save();
                                    return 1;
                                })
                        )
                );
    }
}
