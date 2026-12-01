package se.chalmers.group7.core.registries.rendering;

import se.chalmers.group7.core.registries.StrategyRegistry;
import se.chalmers.group7.core.ui.model.LayoutBlock;

/**
 * A specialized strategy registry for rendering layout blocks. Selects rendering strategies based
 * on the runtime type of a {@link LayoutBlock}.
 *
 * @see BaseRenderStrategy
 * @see RenderContext
 */
public class LayoutRenderRegistry extends StrategyRegistry<LayoutBlock, RenderContext> {
  /**
   * Creates a rendering strategy registry with a named logger.
   *
   * @param name Registry name used to identify its log messages.
   */
  public LayoutRenderRegistry(String name) {
    super(name);
  }
}
