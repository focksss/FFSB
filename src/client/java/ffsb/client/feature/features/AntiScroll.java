package ffsb.client.feature.features;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import ffsb.client.config.ConfigManager;
import ffsb.client.feature.Feature;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;


public class AntiScroll extends Feature {
    public static final AntiScroll INSTANCE = new AntiScroll();

    public AntiScroll() {
        super("nohotbarscroll", "nhs");
    }

    @Override
    public LiteralArgumentBuilder<FabricClientCommandSource> buildCommand(String commandRoot) {
        return literal(commandRoot).then(literal("toggle")
            .executes(ctx -> {
                toggle();
                ctx.getSource().sendFeedback(Component.literal("NoHotbarScroll: " + (enabled ? "ON" : "OFF")));
                ConfigManager.get().antiScrollEnabled = enabled;
                ConfigManager.save();
                return 1;
            })
        );
    }
}
