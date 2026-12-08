package se.chalmers.group7.core.elements.TextBlock;

import static com.raylib.Raylib.*;

import com.raylib.Raylib.Vector2;
import se.chalmers.group7.core.registries.rendering.RenderContext;
import se.chalmers.group7.core.registries.rendering.RenderStrategy;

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
    DrawTextEx(
        textBlock.textFont,
        textBlock.text,
        new Vector2().x(renderContext.getContext().xPos()).y(renderContext.getContext().yPos()),
        textBlock.fontSize,
        1,
        textBlock.drawColor);
  }
}
