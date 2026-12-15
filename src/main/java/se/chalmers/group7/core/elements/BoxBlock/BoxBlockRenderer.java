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
 * @param <T> Which subtype of {@link BoxBlock} this {@link RenderStrategy} is being used for.
 *
 * @see BoxBlock
 * @see BoxProperties
 * @see RenderStrategy
 */
public class BoxBlockRenderer<T extends BoxBlock> implements RenderStrategy<T> {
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
  public void execute(T block, RenderContext context) {
    int topLeftX = context.getContext().xPos() + block.getProperties().getMarginX();
    int topLeftY = context.getContext().yPos() + block.getProperties().getMarginY();
    int width = block.getWidth() - 2 * block.getProperties().getMarginX();
    int height = block.getHeight() - 2 * block.getProperties().getMarginY();

    drawBackground(topLeftX, topLeftY, width, height, block.getProperties().getColor());

    int border = block.getProperties().getBorderSize();

    drawBorder(topLeftX, topLeftY, width, height, border, block.getProperties().getBorderColor());

    topLeftX += border + block.getProperties().getPaddingX();
    width -= 2 * (border + block.getProperties().getPaddingX());
    topLeftY += border + block.getProperties().getPaddingY();
    height -= 2 * (border + block.getProperties().getPaddingY());

    int startPos = (block.getProperties().getDirection() == Direction.row) ? topLeftX : topLeftY;
    drawChildren(block, context, topLeftX, topLeftY, startPos, width, height);
  }

  /**
   * Is used to fill the background of a block with its background color.
   *
   * @param x The x position of the top left corner of the block.
   * @param y The y position of the top left corner of the block.
   * @param width The width of the block.
   * @param height The height of the block.
   * @param color The color of the block.
   */
  protected void drawBackground(int x, int y, int width, int height, Color color) {
    DrawRectangle(x, y, width, height, color);
  }

  /**
   * Is used to draw the border of a block.
   *
   * @param x The x position of the top left corner of the block.
   * @param y The y position of the top left corner of the block.
   * @param width The width of the block.
   * @param height The height of the block.
   * @param thickness The thickness of the border in pixels.
   * @param color The color of the border.
   */
  protected void drawBorder(int x, int y, int width, int height, int thickness, Color color) {
    DrawRectangleLinesEx(
        new Raylib.Rectangle().x(x).y(y).width(width).height(height), thickness, color);
  }

  /**
   * Is used to draw the children of a block within its inner area.
   *
   * @param block The block whose children will be drawn.
   * @param context The active render context.
   * @param xPos The x position of the top left corner of the inner area of the block.
   * @param yPos The y position of the top left corner of the inner area of the block.
   * @param startPos The position to start drawing the children.
   * @param width The width of the inner area of the block.
   * @param height The height of the inner area of the block.
   */
  protected void drawChildren(
      T block, RenderContext context, int xPos, int yPos, int startPos, int width, int height) {
    ScissorMode.begin(xPos, yPos, width, height);

    int position = startPos;
    for (LayoutBlock c : block.getChildren()) {
      int size =
          (block.getProperties().getDirection() == Direction.row) ? c.getWidth() : c.getHeight();

      int x = (block.getProperties().getDirection() == Direction.row) ? position : xPos;
      int y = (block.getProperties().getDirection() == Direction.row) ? yPos : position;

      ScissorMode.begin(x, y, c.getWidth(), c.getHeight());
      context.executeFromRegistry(c, new DrawContext(x, y));
      ScissorMode.end();

      position += size;
    }

    ScissorMode.end();
  }
}
