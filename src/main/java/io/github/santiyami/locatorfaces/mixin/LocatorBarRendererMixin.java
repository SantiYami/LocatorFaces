package io.github.santiyami.locatorfaces.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Applies the fix from VanillaBackport PR #541 by Aracon3 (issue #531) without waiting for an official build:
 * <ul>
 *   <li>skip the locator bar while the HUD is hidden (F1);</li>
 *   <li>lift waypoint icons in front of the experience bar and hotbar (see {@link #locatorfaces$waypointDepth()}).</li>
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
        graphics.pose().translate(0.0F, 0.0F, locatorfaces$waypointDepth());
    }

    /**
     * VanillaBackport draws the waypoints after every HUD layer, back at depth 0, so they end up behind the locator
     * bar background, which NeoForge draws 200 units deeper for every HUD layer before it. PR #541 lifts them by a
     * fixed 3000, which is not enough in modpacks with more than 15 HUD layers before the experience bar: the icons
     * stay hidden. Instead, lift them to just under the front of the visible GUI depth, which NeoForge computes from
     * the number of HUD layers, so they always end up in front of every layer.
     */
    @Unique
    private static float locatorfaces$waypointDepth() {
        // NeoForge's GUI far plane is 11000 + the depth budget for HUD layers; GUI depth is visible up to that budget.
        float visibleDepth = net.neoforged.neoforge.client.ClientHooks.getGuiFarPlane() - 11000.0F;
        return Math.max(3000.0F, visibleDepth - 100.0F);
    }

    @Inject(method = "renderWaypoints", at = @At("RETURN"))
    private void locatorfaces$restorePose(GuiGraphics graphics, CallbackInfo ci) {
        graphics.pose().popPose();
    }
}
