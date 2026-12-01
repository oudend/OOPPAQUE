package se.chalmers.group7.core.registries.rendering;

import se.chalmers.group7.core.registries.Strategy;
import se.chalmers.group7.core.ui.model.LayoutBlock;

/**
 * Base strategy for rendering layout blocks. Extracts the rendering position from the execution
 * context and delegates rendering to the subclass implementation.
 *
 * @param <T> Type of layout block handled by this strategy.
 */
public abstract class RenderStrategy<T extends LayoutBlock> implements Strategy<T, RenderContext> {
  /**
   * {@inheritDoc}
   *
   * <p>Delegates rendering to {@link #draw} using the position provided by the execution context.
   */
  @Override
  public final void execute(T block, RenderContext context) {
    draw(block, context.xPos(), context.yPos());
  }

  /**
   * Renders the given layout block at the specified position.
   *
   * @param block Layout block to render.
   * @param xPos Horizontal rendering position.
   * @param yPos Vertical rendering position.
   */
  protected abstract void draw(T block, int xPos, int yPos);
}
