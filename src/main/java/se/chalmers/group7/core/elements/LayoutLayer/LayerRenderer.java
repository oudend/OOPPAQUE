package se.chalmers.group7.core.elements.LayoutLayer;

import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.*;
import static com.raylib.Raylib.Vector2Zero;

import com.raylib.Raylib;
import se.chalmers.group7.core.modes.ScissorMode;
import se.chalmers.group7.core.modes.TextureMode;
import se.chalmers.group7.core.registries.rendering.RenderContext;
import se.chalmers.group7.core.registries.rendering.RenderStrategy;

public class LayerRenderer implements RenderStrategy<LayoutLayer> {
  @Override
  public void execute(LayoutLayer layer, RenderContext context) {
    TextureMode.begin(layer.getCanvas());
    ScissorMode.begin(0, 0, layer.getWidth(), layer.getHeight());
    context.executeFromRegistry(layer.getRoot(), context.getContext());
    ScissorMode.end();
    TextureMode.end();

    Raylib.Rectangle rect =
        new Raylib.Rectangle()
            .x(layer.xPos)
            .y(layer.yPos)
            .width(layer.getWidth())
            .height(-layer.getHeight());
    DrawTextureRec(layer.getCanvas().texture(), rect, Vector2Zero(), WHITE);
  }
}
