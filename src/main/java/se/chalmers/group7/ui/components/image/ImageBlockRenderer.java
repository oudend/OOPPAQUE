package se.chalmers.group7.ui.components.image;

import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.*;

import se.chalmers.group7.ui.layout.Bounds;
import se.chalmers.group7.ui.rendering.registries.DrawContext;
import se.chalmers.group7.ui.rendering.registries.RenderContext;
import se.chalmers.group7.ui.rendering.registries.RenderStrategy;

/** Provides the rendering strategy for {@link ImageBlock} instances. */
public class ImageBlockRenderer implements RenderStrategy<ImageBlock> {
  /**
   * {@inheritDoc}
   *
   * <p>Renders the image at the position specified by the rendering context, scaled to the
   * dimensions returned by the block.
   *
   * @param imageBlock The image block to render.
   * @param renderContext {@inheritDoc}
   */
  @Override
  public void execute(ImageBlock imageBlock, RenderContext renderContext) {
    Bounds bounds = renderContext.getContext().getStoredBounds().apply(imageBlock);

    DrawContext context = renderContext.getContext();

    Rectangle destination =
        new Rectangle()
            .x(bounds.x())
            .y(bounds.y())
            .width(imageBlock.getWidth())
            .height(imageBlock.getHeight());

    DrawTexturePro(imageBlock.texture, imageBlock.source, destination, Vector2Zero(), 0, WHITE);
  }
}
