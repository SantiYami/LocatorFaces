package io.github.santiyami.locatorfaces.mixin;

import net.neoforged.neoforge.client.gui.GuiLayerManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

/** NeoForge draws HUD layer number i at depth i * 200; this exposes the ordered list. */
@Mixin(value = GuiLayerManager.class, remap = false)
public interface GuiLayerManagerAccessor {
    @Accessor("layers")
    List<GuiLayerManager.NamedLayer> locatorfaces$getLayers();
}
