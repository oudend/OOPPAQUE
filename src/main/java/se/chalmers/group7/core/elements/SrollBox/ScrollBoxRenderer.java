package se.chalmers.group7.core.elements.SrollBox;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlockRenderer;
import se.chalmers.group7.core.registries.rendering.RenderContext;

/**
 * Renderer for {@link ScrollBox} that renders the children of the block according to a
 * scroll-offset.
 *
 * @see BoxBlockRenderer
 */
public class ScrollBoxRenderer extends BoxBlockRenderer<ScrollBox> {
  /**
   * {@inheritDoc}
   *
   * <p>Draws the children with a scroll-offset.
   *
   * @param block The block whose children will be drawn.
   * @param context The active render context.
   * @param xPos The x position of the top left corner of the inner area of the block.
   * @param yPos The y position of the top left corner of the inner area of the block.
   * @param startPos The position to start drawing the children.
   * @param width The width of the inner area of the block.
   * @param height The height of the inner area of the block.
   */
  @Override
  protected void drawChildren(
      ScrollBox block,
      RenderContext context,
      int xPos,
      int yPos,
      int startPos,
      int width,
      int height) {
    super.drawChildren(
        block, context, xPos, yPos, startPos - block.getScrollPosition(), width, height);
  }
}
