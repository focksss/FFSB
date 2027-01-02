package ffsb.client.mixin;

import ffsb.client.Keybinds;
import ffsb.client.feature.features.Autoclicker;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static ffsb.client.FFSBClient.MC;

@Mixin(Minecraft.class)
public abstract class MinecraftAttackMixin {
    @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
    private void cancelVanillaAttack(CallbackInfoReturnable<Boolean> cir) {
        Autoclicker ac = Autoclicker.INSTANCE;
        if (!ac.isEnabled()) {
            return;
        }
        if (ac.pendingSyntheticAttacks > 0) {
            ac.pendingSyntheticAttacks--;
            return;
        }
        if (ac.held || Keybinds.autoclickRun.isDown()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true)
    private void blockContinuousAttack(boolean down, CallbackInfo ci) {
        Autoclicker ac = Autoclicker.INSTANCE;
        if (ac.isEnabled() && (ac.held || Keybinds.autoclickRun.isDown())) {
            MC.options.keyAttack.setDown(false);
            ci.cancel();
        }
    }
}
