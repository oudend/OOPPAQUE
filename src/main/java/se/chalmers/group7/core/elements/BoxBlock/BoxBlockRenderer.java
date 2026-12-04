package se.chalmers.group7.core.elements.BoxBlock;

import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.modes.ScissorMode;
import se.chalmers.group7.core.registries.rendering.DrawContext;
import se.chalmers.group7.core.registries.rendering.RenderContext;
import se.chalmers.group7.core.registries.rendering.RenderStrategy;

/**
 * Provides the rendering strategy for {@link BoxBlock} instances.
 *
 * <p>Renders the background and border of the box and delegates the rendering of its children.
 * Children are positioned sequentially along the layout axis according to the associated {@link
 * BoxProperties}.
 *
 * <p>Child rendering is clipped to both the content area of the box and the bounds of the
 * individual child using {@link ScissorMode}.
 *
 * @see BoxBlock
 * @see BoxProperties
 * @see RenderStrategy
 */
public class BoxBlockRenderer implements RenderStrategy<BoxBlock> {
  /**
   * {@inheritDoc}
   *
   * <p>Renders a box with properties defined in {@link BoxProperties}. If the box has children, it
   * renders them as well.
   *
   * @param block The block to render.
   * @param context The rendering context.
   */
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

    ScissorMode.begin(topLeftX, topLeftY, width, height);

    int position = (block.getProperties().getDirection() == Direction.row) ? topLeftX : topLeftY;
    for (LayoutBlock c : block.getChildren()) {
      int size =
          (block.getProperties().getDirection() == Direction.row) ? c.getWidth() : c.getHeight();

      int x = (block.getProperties().getDirection() == Direction.row) ? position : topLeftX;
      int y = (block.getProperties().getDirection() == Direction.row) ? topLeftY : position;

      ScissorMode.begin(x, y, c.getWidth(), c.getHeight());
      context.executeFromRegistry(c, new DrawContext(x, y));
      ScissorMode.end();

      position += size;
    }

    ScissorMode.end();
  }
}
