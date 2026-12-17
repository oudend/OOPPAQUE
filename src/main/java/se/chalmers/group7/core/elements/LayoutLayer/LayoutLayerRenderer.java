package se.chalmers.group7.core.elements.LayoutLayer;

import static com.raylib.Colors.BLANK;
import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.*;

import com.raylib.Raylib.Rectangle;
import se.chalmers.group7.core.modes.ScissorMode;
import se.chalmers.group7.core.modes.TextureMode;
import se.chalmers.group7.core.registries.rendering.RenderContext;
import se.chalmers.group7.core.registries.rendering.RenderStrategy;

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
    draw(layer, context);

    Rectangle rect = new Rectangle().x(0).y(0).width(layer.getWidth()).height(-layer.getHeight());
    DrawTextureRec(
        layer.getCanvas().texture(), rect, new Vector2().x(layer.xPos).y(layer.yPos), WHITE);
  }

  /**
   * Draws the layers elements onto its render texture.
   *
   * @param layer The layer to draw.
   * @param context Execution context received from {@code execute}.
   */
  protected void draw(LayoutLayer layer, RenderContext context) {
    TextureMode.begin(layer.getCanvas());

    ClearBackground(BLANK);

    ScissorMode.begin(0, 0, layer.getWidth(), layer.getHeight());
    context.executeFromRegistry(layer.getRoot(), context.getContext());
    ScissorMode.end();

    TextureMode.end();
  }
}
