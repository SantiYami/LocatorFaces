package io.github.santiyami.locatorfaces.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Applies the fix from VanillaBackport PR #541 by Aracon3 (issue #531) without waiting for an official build:
 * <ul>
 *   <li>skip the locator bar while the HUD is hidden (F1);</li>
 *   <li>lift waypoint icons to z = 3000 so they render above the experience bar and hotbar.</li>
 * </ul>
 *
 * @see <a href="https://github.com/ItsBlackGear/VanillaBackport/pull/541">VanillaBackport PR #541</a>
 */
@Pseudo
@Mixin(targets = "com.blackgear.vanillabackport.client.api.modules.waypoints.LocatorBarRenderer", remap = false)
public abstract class LocatorBarRendererMixin {

    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void locatorfaces$hideBackgroundWithF1(GuiGraphics graphics, CallbackInfo ci) {
        if (Minecraft.getInstance().options.hideGui) ci.cancel();
    }

    @Inject(method = "renderWaypoints", at = @At("HEAD"), cancellable = true)
    private void locatorfaces$liftWaypoints(GuiGraphics graphics, CallbackInfo ci) {
        if (Minecraft.getInstance().options.hideGui) {
            ci.cancel();
            return;
        }
        graphics.pose().pushPose();
        graphics.pose().translate(0.0F, 0.0F, 3000.0F);
    }

    @Inject(method = "renderWaypoints", at = @At("RETURN"))
    private void locatorfaces$restorePose(GuiGraphics graphics, CallbackInfo ci) {
        graphics.pose().popPose();
    }
}
