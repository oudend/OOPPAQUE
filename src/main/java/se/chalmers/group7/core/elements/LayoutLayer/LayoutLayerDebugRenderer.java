package se.chalmers.group7.core.elements.LayoutLayer;

import static com.raylib.Raylib.DrawFPS;

import se.chalmers.group7.core.modes.TextureMode;
import se.chalmers.group7.core.registries.rendering.RenderContext;

public class LayoutLayerDebugRenderer extends LayoutLayerRenderer {
  /**
   * {@inheritDoc}
   *
   * <p>Also draws the windows current FPS in the bottom right corner of the layer.
   *
   * @param layer The layer to draw.
   * @param context Execution context received from {@code execute}.
   */
  @Override
  public void draw(LayoutLayer layer, RenderContext context) {
    super.draw(layer, context);

    TextureMode.begin(layer.getCanvas());
    DrawFPS(layer.getWidth() - 120, layer.getHeight() - 25);
    TextureMode.end();
  }
}
