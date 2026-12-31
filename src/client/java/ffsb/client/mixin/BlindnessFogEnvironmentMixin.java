package ffsb.client.mixin;

import ffsb.client.feature.features.Antiblind;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.BlindnessFogEnvironment;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlindnessFogEnvironment.class)
public abstract class BlindnessFogEnvironmentMixin {
    @Inject(method = "setupFog", at = @At("TAIL"))
    private void setupNoFog(FogData fog, Camera camera, ClientLevel level, float renderDistance, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (Antiblind.INSTANCE.isEnabled()) {
            fog.environmentalStart = 0.25F * renderDistance;
            fog.environmentalEnd = renderDistance;
            fog.skyEnd = renderDistance * 0.8F;
            fog.cloudEnd = renderDistance * 0.8F;
        }
    }

    @Inject(method = "getModifiedDarkness", at = @At("HEAD"), cancellable = true)
    private void noBlindnessDarkness(LivingEntity entity, float darkness, float partialTickTime, CallbackInfoReturnable<Float> cir) {
        if (Antiblind.INSTANCE.isEnabled()) cir.setReturnValue(0.0F);
    }
}
