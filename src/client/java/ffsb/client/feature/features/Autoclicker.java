package ffsb.client.feature.features;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import ffsb.client.config.ConfigManager;
import ffsb.client.feature.Feature;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;

import static ffsb.client.FFSBClient.MC;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class Autoclicker extends Feature {
    public static Autoclicker INSTANCE = new Autoclicker();

    public float avgCps = 10.0F;
    public float randomizationFactor = 0.1F;

    public boolean held = false;
    public int pendingSyntheticAttacks = 0;

    private long lastHitTime = System.currentTimeMillis();
    private double interval = 100;

    public Autoclicker() { super("autoclick", "ac"); }

    @Override
    public void onTick() {
        if (!isEnabled() || !held) {
            return;
        }
        clearAttackKeyState();
        autoclick(avgCps);
    }

    public void clearAttackKeyState() {
        MC.options.keyAttack.setDown(false);
        while (MC.options.keyAttack.consumeClick()) {
            // cancel
        }
    }

    public void autoclick(float cps) {
        long time = System.currentTimeMillis();
        if (time < lastHitTime + interval) return;
        LocalPlayer player = MC.player;
        if (player == null) return;
        if (MC.gameMode != null) {
            lastHitTime = time;
            interval = (1000.0F / cps) * (1.0 + ((2.0 * Math.random()) - 1.0) * randomizationFactor);
            pendingSyntheticAttacks++;
            KeyMapping.click(MC.options.keyAttack.getDefaultKey());
        }
    }

    public void autoclick() {
        autoclick(avgCps);
    }

    @Override
    public LiteralArgumentBuilder<FabricClientCommandSource> buildCommand(String commandRoot) {
        return literal(commandRoot)
                .then(literal("toggle")
                        .executes(ctx -> {
                            toggle();
                            ctx.getSource().sendFeedback(Component.literal("Autoclicker: " + (enabled ? "ON" : "OFF")));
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
