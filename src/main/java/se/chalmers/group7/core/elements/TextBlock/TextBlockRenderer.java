package se.chalmers.group7.core.elements.TextBlock;

import static com.raylib.Raylib.*;

import se.chalmers.group7.core.registries.rendering.RenderContext;
import se.chalmers.group7.core.registries.rendering.RenderStrategy;

public class TextBlockRenderer implements RenderStrategy<TextBlock> {
  @Override
  public void execute(TextBlock textBlock, RenderContext renderContext) {
    DrawText(
        textBlock.text,
        renderContext.getContext().xPos(),
        renderContext.getContext().yPos(),
        textBlock.fontSize,
        textBlock.drawColor);
  }
}
