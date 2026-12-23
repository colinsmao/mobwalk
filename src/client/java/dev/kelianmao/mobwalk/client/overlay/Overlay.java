package dev.kelianmao.mobwalk.client.overlay;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface Overlay {
  String id();

  void render(GuiGraphicsExtractor graphics);

  default boolean isVisible() {
    return true;
  }
}
