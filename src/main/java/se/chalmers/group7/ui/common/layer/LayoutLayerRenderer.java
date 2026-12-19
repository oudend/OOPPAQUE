package se.chalmers.group7.ui.common.layer;

import se.chalmers.group7.graphics.modes.ScissorMode;
import se.chalmers.group7.ui.layout.Bounds;
import se.chalmers.group7.ui.rendering.registries.RenderContext;
import se.chalmers.group7.ui.rendering.registries.RenderStrategy;

/** Provides the rendering strategy for {@link LayoutLayer} instances. */
public class LayoutLayerRenderer implements RenderStrategy<LayoutLayer> {
  /**
   * {@inheritDoc}
   *
   * <p>Renders the layer's root block within the layer's dimensions and draws the resulting layer
   * at its associated position.
   *
   * @param layer The layer to render.
   * @param context {@inheritDoc}
   */
  @Override
  public void execute(LayoutLayer layer, RenderContext context) {
    Bounds bounds = context.getContext().getStoredBounds().apply(layer);
    ScissorMode.begin(bounds.x(), bounds.y(), bounds.width(), bounds.height());
    context.executeFromRegistry(layer.getRoot(), context.getContext());
    ScissorMode.end();
  }
}
