package se.chalmers.group7.ui.components.text;

import static com.raylib.Raylib.*;

import se.chalmers.group7.ui.layout.Bounds;
import se.chalmers.group7.ui.rendering.registries.RenderContext;
import se.chalmers.group7.ui.rendering.registries.RenderStrategy;

/** Provides the rendering strategy for {@link TextBlock} instances. */
public class TextBlockRenderer implements RenderStrategy<TextBlock> {
  /**
   * {@inheritDoc}
   *
   * <p>Renders the text at the position specified by the rendering context, using the block's font
   * size and color.
   *
   * @param textBlock The text block to render.
   * @param renderContext {@inheritDoc}
   */
  @Override
  public void execute(TextBlock textBlock, RenderContext renderContext) {
    Bounds bounds = renderContext.getContext().getStoredBounds().apply(textBlock);

    DrawText(textBlock.text, bounds.x(), bounds.y(), textBlock.fontSize, textBlock.drawColor);
  }
}
