package ffsb.client.feature.features;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import ffsb.client.config.ConfigManager;
import ffsb.client.feature.Feature;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class Antiblind extends Feature {
    public static Antiblind INSTANCE = new Antiblind();

    public Antiblind() { super("antiblind", "ab"); }

    @Override
    public void onTick() {

    }

    @Override
    public LiteralArgumentBuilder<FabricClientCommandSource> buildCommand(String commandRoot) {
        return literal(commandRoot)
            .then(literal("toggle")
                .executes(ctx -> {
                    toggle();
                    ctx.getSource().sendFeedback(Component.literal("Antiblind: " + (enabled ? "ON" : "OFF")));
                    ConfigManager.get().antiBlindEnabled = enabled;
                    ConfigManager.save();
                    return 1;
                })
            );
    }
}
