package io.github.santiyami.locatorfaces.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.ClientHooks;
import net.neoforged.neoforge.client.gui.GuiLayerManager;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

/**
 * Applies the fix from VanillaBackport PR #541 by Aracon3 (issue #531) without waiting for an official build:
 * <ul>
 *   <li>skip the locator bar while the HUD is hidden (F1);</li>
 *   <li>draw waypoint icons in front of the locator bar and hotbar, behind the level number (see {@link #locatorfaces$waypointDepth()}).</li>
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
     * bar background, which NeoForge draws on the experience bar layer, 200 units deeper per HUD layer before it.
     * PR #541 lifts them by a fixed 3000, which is not enough in modpacks with many HUD layers.
     *
     * <p>Instead, put them just behind the experience level layer: in front of the locator bar background (an earlier
     * layer) but behind the level number, like the vanilla locator bar. If that layer can't be found, put them at
     * the front of the visible GUI depth, so they are never hidden.
     */
    @Unique
    private static float locatorfaces$waypointDepth() {
        float levelDepth = locatorfaces$layerDepth(VanillaGuiLayers.EXPERIENCE_LEVEL);
        float barDepth = locatorfaces$layerDepth(VanillaGuiLayers.EXPERIENCE_BAR);
        if (levelDepth > 0.0F && barDepth >= 0.0F && levelDepth > barDepth + 1.0F) {
            return levelDepth - 1.0F;
        }
        // NeoForge's GUI far plane is 11000 + the depth budget for HUD layers; GUI depth is visible up to that budget.
        float visibleDepth = ClientHooks.getGuiFarPlane() - 11000.0F;
        return Math.max(3000.0F, visibleDepth - 100.0F);
    }

    /** Depth NeoForge draws a HUD layer at, or -1 if it isn't registered. */
    @Unique
    private static float locatorfaces$layerDepth(ResourceLocation layer) {
        var manager = ((GuiAccessor) Minecraft.getInstance().gui).locatorfaces$getLayerManager();
        List<GuiLayerManager.NamedLayer> layers = ((GuiLayerManagerAccessor) manager).locatorfaces$getLayers();
        for (int i = 0; i < layers.size(); i++) {
            if (layers.get(i).name().equals(layer)) {
                return i * GuiLayerManager.Z_SEPARATION;
            }
        }
        return -1.0F;
    }

    @Inject(method = "renderWaypoints", at = @At("RETURN"))
    private void locatorfaces$restorePose(GuiGraphics graphics, CallbackInfo ci) {
        graphics.pose().popPose();
    }
}
