package se.chalmers.group7.core.elements.BoxBlock;

import static com.raylib.Raylib.*;
import static com.raylib.Raylib.EndScissorMode;

import com.raylib.Raylib;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.rendering.DrawContext;
import se.chalmers.group7.core.registries.rendering.RenderContext;
import se.chalmers.group7.core.registries.rendering.RenderStrategy;

public class BoxBlockRenderer implements RenderStrategy<BoxBlock> {
  @Override
  public void execute(BoxBlock block, RenderContext context) {
    int topLeftX = context.getContext().xPos() + block.getProperties().getMarginX();
    int topLeftY = context.getContext().yPos() + block.getProperties().getMarginY();
    int width = block.getWidth() - 2 * block.getProperties().getMarginX();
    int height = block.getHeight() - 2 * block.getProperties().getMarginY();

    DrawRectangle(topLeftX, topLeftY, width, height, block.getProperties().getColor());

    DrawRectangleLinesEx(
        new Raylib.Rectangle().x(topLeftX).y(topLeftY).width(width).height(height),
        block.getProperties().getBorderSize(),
        block.getProperties().getBorderColor());

    int border = block.getProperties().getBorderSize();

    topLeftX += border + block.getProperties().getPaddingX();
    width -= 2 * (border + block.getProperties().getPaddingX());
    topLeftY += border + block.getProperties().getPaddingY();
    height -= 2 * (border + block.getProperties().getPaddingY());

    int position = (block.getProperties().getDirection() == Direction.row) ? topLeftX : topLeftY;
    for (LayoutBlock c : block.getChildren()) {
      int size =
          (block.getProperties().getDirection() == Direction.row) ? c.getWidth() : c.getHeight();

      int x = (block.getProperties().getDirection() == Direction.row) ? position : topLeftX;
      int y = (block.getProperties().getDirection() == Direction.row) ? topLeftY : position;

      BeginScissorMode(
          x,
          y,
          Math.min(c.getWidth(), Math.max(0, topLeftX + width - x)),
          Math.min(c.getHeight(), Math.max(0, topLeftY + height - y)));
      context.executeFromRegistry(c, new DrawContext(x, y));
      EndScissorMode();

      position += size;
    }
  }
}
