package ffsb.client.mixin;

import ffsb.client.feature.features.Freelook;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static ffsb.client.FFSBClient.MC;

@Mixin(Camera.class)
public abstract class CameraMixin {
    @Shadow protected abstract void setRotation(float yaw, float pitch);

    @Shadow protected abstract void setPosition(double x, double y, double z);

    @Inject(method = "update", at = @At("TAIL"))
    private void onUpdate(DeltaTracker deltaTracker, CallbackInfo ci) {
        if (Freelook.INSTANCE.isEnabled()) {
            LocalPlayer player = MC.player;
            if (player == null) return;
            setRotation(Freelook.yaw, Freelook.pitch);

            Vec3 pos = player.getEyePosition(deltaTracker.getGameTimeDeltaTicks());

            double yawRad = Math.toRadians(Freelook.yaw);
            double pitchRad = -Math.toRadians(Freelook.pitch);
            setPosition(
                pos.x + (Freelook.distance * Math.cos(pitchRad) * Math.sin(yawRad)),
                pos.y + player.getEyeHeight() - (Freelook.distance * Math.sin(pitchRad)),
                pos.z - (Freelook.distance * Math.cos(pitchRad) * Math.cos(yawRad))
            );
        }
    }
}
