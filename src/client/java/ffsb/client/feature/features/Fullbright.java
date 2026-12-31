package ffsb.client.feature.features;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import ffsb.client.config.Config;
import ffsb.client.config.ConfigManager;
import ffsb.client.feature.Feature;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class Fullbright extends Feature {
    public static Fullbright INSTANCE = new Fullbright();

    public static float gamma = 1000.0F;

    public Fullbright() { super("Fullbright", "fb"); }

    @Override
    public LiteralArgumentBuilder<FabricClientCommandSource> buildCommand(String commandRoot) {
        return literal(commandRoot)
            .then(literal("toggle")
                .executes(ctx -> {
                    toggle();
                    ctx.getSource().sendFeedback(Component.literal("Fullbright: " + (enabled ? "ON" : "OFF")));
                    ConfigManager.get().antiBlindEnabled = enabled;
                    ConfigManager.save();
                    return 1;
                })
            )
            .then(literal("gamma")
                .then(argument("gamma", FloatArgumentType.floatArg())
                    .executes(ctx -> {
                        gamma = FloatArgumentType.getFloat(ctx, "gamma");
                        ctx.getSource().sendFeedback(Component.literal("Fullbright gamma set to: " + gamma));
                        ConfigManager.get().fullbrightGamma = gamma;
                        ConfigManager.save();
                        return 1;
                    })
                )
            );
    }
}
