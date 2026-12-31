package ffsb.client.mixin;

import ffsb.client.feature.features.AntiScroll;
import ffsb.client.feature.features.Freelook;
import net.minecraft.client.MouseHandler;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseMixin {
    @Shadow private double accumulatedDX;
    @Shadow private double accumulatedDY;

    @Inject(method = "onMove", at = @At("HEAD"), cancellable = true)
    private void onMove(long handle, double xpos, double ypos, double xrel, double yrel, CallbackInfo ci) {
        if (Freelook.INSTANCE.isEnabled()) {
            Freelook.onMouseMove(xrel, yrel);
            accumulatedDX = 0;
            accumulatedDY = 0;
            ci.cancel();
        }
    }

    @Redirect(
        method = "onScroll",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/player/Inventory;setSelectedSlot(I)V"
        )
    )
    private void preventHotbarScroll(Inventory inventory, int slot) {
        if (AntiScroll.INSTANCE.isEnabled()) {
            return;
        }
        inventory.setSelectedSlot(slot);
    }
}
