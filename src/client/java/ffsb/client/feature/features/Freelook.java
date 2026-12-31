package ffsb.client.feature.features;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import ffsb.client.feature.Feature;
import ffsb.client.util.MovementUtil;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.CameraType;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;

import static ffsb.client.FFSBClient.MC;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class Freelook extends Feature {
    public static final Freelook INSTANCE = new Freelook();

    private static CameraType lastPerspective;

    public static float distance = 3.0F;

    public static float pitch = 0.0F;
    public static float yaw = 0.0F;

    public Freelook() {
        super("freelook", "fl");
    }

    public static void onMouseMove(double dx, double dy) {
        if (!Freelook.INSTANCE.isEnabled() || MC.player == null) return;

        float sense = MC.options.sensitivity().get().floatValue() * 0.6F + 0.2F;
        float factor = sense * sense * sense * 8.0F;

        yaw += (float)(dx * factor * 0.15F);
        pitch -= (float)(dy * factor * 0.15F);
        pitch = Math.max(-90.0F, Math.min(90.0F, pitch));
    }

    @Override
    public void onEnable() {
        LocalPlayer player = MC.player;
        if (player == null) return;

        lastPerspective = MC.options.getCameraType();
        MC.options.setCameraType(CameraType.THIRD_PERSON_BACK);

        float lastPitch = player.getXRot();
        float lastYaw = player.getYRot();

        MovementUtil.currentPitch = lastPitch;
        MovementUtil.currentYaw = lastYaw;

        pitch = lastPitch;
        yaw = lastYaw;
    }
    @Override
    public void onDisable() {
        MC.options.setCameraType(lastPerspective);
    }

    @Override
    public LiteralArgumentBuilder<FabricClientCommandSource> buildCommand(String commandRoot) {
        return literal(commandRoot)
            .then(literal("toggle")
                .executes(ctx -> {
                    toggle();
                    ctx.getSource().sendFeedback(Component.literal("Freelook: " + (enabled ? "ON" : "OFF")));
                    return 1;
                })
            )
            .then(literal("t")
                .executes(ctx -> {
                    toggle();
                    ctx.getSource().sendFeedback(
                            Component.literal("Freelook: "
                                    + (enabled ? "ON" : "OFF"))
                    );
                    return 1;
                })
            )
            .then(literal("distance")
                .then(argument("meters", DoubleArgumentType.doubleArg(0.1))
                    .executes(ctx -> {
                        double arg = DoubleArgumentType.getDouble(ctx, "meters");
                        distance = (float) arg;
                        ctx.getSource().sendFeedback(
                            Component.literal("Freelook distance set to " + arg + "m")
                        );
                        return 1;
                    })
                )
            )
            .then(literal("distance")
                .then(argument("meters", DoubleArgumentType.doubleArg(0.1))
                    .executes(ctx -> {
                        double arg = DoubleArgumentType.getDouble(ctx, "meters");
                        distance = (float) arg;
                        ctx.getSource().sendFeedback(
                            Component.literal("Freelook distance set to " + arg + "m")
                        );
                        return 1;
                    })
                )
            );
    }
}
