package se.chalmers.group7.core.registries.rendering;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.RecursiveRegistry;

/**
 * A specialized strategy registry for rendering layout blocks. Selects rendering strategies based
 * on the runtime type of a {@link LayoutBlock}.
 *
 * @see DrawContext
 * @see RenderContext
 */
public class LayoutRenderRegistry
    extends RecursiveRegistry<LayoutBlock, DrawContext, RenderContext> {
  /**
   * Creates a rendering strategy registry with a named logger.
   *
   * @param name Registry name used to identify its log messages.
   */
  public LayoutRenderRegistry(String name) {
    super(name);
  }

  /**
   * {@inheritDoc}
   *
   * @param c The base context.
   * @return Wrapped {@link RenderContext}.
   */
  @Override
  protected RenderContext createContext(DrawContext c) {
    return new RenderContext(c, this::dispatch, this::dispatchAs);
  }
}
