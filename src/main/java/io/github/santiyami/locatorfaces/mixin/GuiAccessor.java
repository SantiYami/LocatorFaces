package io.github.santiyami.locatorfaces.mixin;

import net.minecraft.client.gui.Gui;
import net.neoforged.neoforge.client.gui.GuiLayerManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Reads the HUD layer list, to find how deep NeoForge draws each layer. */
@Mixin(Gui.class)
public interface GuiAccessor {
    @Accessor("layerManager")
    GuiLayerManager locatorfaces$getLayerManager();
}
