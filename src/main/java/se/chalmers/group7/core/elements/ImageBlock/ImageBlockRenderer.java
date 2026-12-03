package se.chalmers.group7.core.elements.ImageBlock;

import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.*;

import se.chalmers.group7.core.registries.rendering.DrawContext;
import se.chalmers.group7.core.registries.rendering.RenderContext;
import se.chalmers.group7.core.registries.rendering.RenderStrategy;

public class ImageBlockRenderer implements RenderStrategy<ImageBlock> {
  @Override
  public void execute(ImageBlock imageBlock, RenderContext renderContext) {
    DrawContext context = renderContext.getContext();

    Rectangle destination =
        new Rectangle()
            .x(context.xPos())
            .y(context.yPos())
            .width(imageBlock.getWidth())
            .height(imageBlock.getHeight());

    DrawTexturePro(imageBlock.texture, imageBlock.source, destination, Vector2Zero(), 0, WHITE);
  }
}
