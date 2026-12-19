package se.chalmers.group7.ui.common.layer;

import static com.raylib.Raylib.DrawFPS;

import se.chalmers.group7.ui.layout.Bounds;
import se.chalmers.group7.ui.rendering.registries.RenderContext;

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
  public void execute(LayoutLayer layer, RenderContext context) {
    super.execute(layer, context);

    Bounds bounds = context.getContext().getStoredBounds().apply(layer);

    DrawFPS(bounds.x() + bounds.width() - 120, bounds.y() + bounds.height() - 25);
  }
}
