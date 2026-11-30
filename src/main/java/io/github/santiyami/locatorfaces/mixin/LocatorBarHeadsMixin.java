package io.github.santiyami.locatorfaces.mixin;

import com.blackgear.vanillabackport.client.api.modules.waypoints.LocatorBarRenderer;
import com.blackgear.vanillabackport.client.api.modules.waypoints.WaypointStyle;
import com.blackgear.vanillabackport.client.api.modules.waypoints.WaypointStyleManager;
import com.blackgear.vanillabackport.common.api.modules.waypoints.TrackedWaypoint;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.PlayerFaceRenderer;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Distance-scaled player faces, inspired by headlocatorbar by MCRcortex.
 * <p>
 * When VanillaBackport's {@code locator_display_player_heads} option is enabled, the player's face replaces
 * the waypoint icon at every distance and scales with it (sprite size when near, 5 px when far), instead of
 * VanillaBackport's small bordered head that only shows up close.
 * <p>
 * Targets the internal lambda of {@code renderWaypoints}. If a future VanillaBackport version changes it,
 * these injectors are skipped ({@code require = 0}) and the original rendering is used instead of crashing.
 *
 * @see <a href="https://github.com/MCRcortex/headlocatorbar">headlocatorbar</a>
 */
@Mixin(value = LocatorBarRenderer.class, remap = false)
public abstract class LocatorBarHeadsMixin {
    @Unique
    private static final String WAYPOINT_LAMBDA = "lambda$renderWaypoints$6(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/level/Level;ILnet/minecraft/client/gui/GuiGraphics;ILcom/blackgear/vanillabackport/common/api/modules/waypoints/TrackedWaypoint;)V";

    @Unique
    private TrackedWaypoint locatorfaces$waypoint;

    @Inject(method = WAYPOINT_LAMBDA, at = @At("HEAD"), require = 0)
    private void locatorfaces$captureWaypoint(Entity camera, Level level, int top, GuiGraphics graphics, int screenMiddle, TrackedWaypoint waypoint, CallbackInfo ci) {
        this.locatorfaces$waypoint = waypoint;
    }

    /** Disable VanillaBackport's small bordered head; the face is drawn in place of the blit below. */
    @Redirect(
        method = WAYPOINT_LAMBDA,
        at = @At(value = "INVOKE", target = "Lcom/blackgear/vanillabackport/client/api/modules/waypoints/LocatorBarRenderer;renderPlayerHeads(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/GuiGraphics;IIILcom/blackgear/vanillabackport/common/api/modules/waypoints/TrackedWaypoint;)Z"),
        require = 0
    )
    private boolean locatorfaces$skipSmallHead(Minecraft minecraft, GuiGraphics graphics, int x, int y, int color, TrackedWaypoint waypoint) {
        return false;
    }

    @Redirect(
        method = WAYPOINT_LAMBDA,
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blit(Lnet/minecraft/resources/ResourceLocation;IIFFIIII)V"),
        require = 0
    )
    private void locatorfaces$blitHead(GuiGraphics graphics, ResourceLocation sprite, int x, int y, float u, float v, int width, int height, int texWidth, int texHeight) {
        TrackedWaypoint waypoint = this.locatorfaces$waypoint;
        this.locatorfaces$waypoint = null;
        if (waypoint == null || !locatorfaces$drawHead(graphics, waypoint, x, y, width)) {
            graphics.blit(sprite, x, y, u, v, width, height, texWidth, texHeight);
        }
    }

    @Unique
    private static boolean locatorfaces$drawHead(GuiGraphics graphics, TrackedWaypoint waypoint, int x, int y, int spriteSize) {
        if (!VanillaBackport.CLIENT_CONFIG.locatorDisplayPlayerHeads.get()) return false;

        Minecraft minecraft = Minecraft.getInstance();
        Entity camera = minecraft.getCameraEntity();
        if (camera == null || minecraft.getConnection() == null) return false;

        var uuid = waypoint.id().left();
        if (uuid.isEmpty()) return false;
        PlayerInfo info = minecraft.getConnection().getPlayerInfo(uuid.get());
        if (info == null) return false;

        // Size by distance: sprite size when near, 5 px when far
        WaypointStyle style = WaypointStyleManager.INSTANCE.get(waypoint.icon().style);
        float distance = Mth.sqrt((float) waypoint.distanceSquared(camera));
        float range = Math.max(1.0F, style.farDistance() - style.nearDistance());
        float progress = 1.0F - Mth.clamp((distance - style.nearDistance()) / range, 0.0F, 1.0F);
        float size = Mth.lerp(progress, 5.0F, (float) spriteSize);

        Player player = minecraft.level != null ? minecraft.level.getPlayerByUUID(uuid.get()) : null;
        boolean upsideDown = player != null && PlayerRenderer.isEntityUpsideDown(player);
        boolean showHat = player == null || player.isModelPartShown(PlayerModelPart.HAT);

        // VanillaBackport tints the sprite with the waypoint color; the skin is drawn untinted
        graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        graphics.pose().pushPose();
        graphics.pose().translate(x + spriteSize / 2.0F, y + spriteSize / 2.0F, 0.0F);
        graphics.pose().scale(size / 8.0F, size / 8.0F, 1.0F);
        PlayerFaceRenderer.draw(graphics, info.getSkin().texture(), -4, -4, 8, showHat, upsideDown);
        graphics.pose().popPose();
        return true;
    }
}
