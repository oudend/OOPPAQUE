package se.chalmers.group7.core.registries.rendering;

import java.util.function.BiConsumer;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.RecursiveRegistry;
import se.chalmers.group7.core.registries.RegistryContext;
import se.chalmers.group7.core.registries.TypedDispatcher;

/**
 * Context used for layout rendering, supporting recursive dispatches to the rendering registry.
 *
 * @see RenderStrategy
 */
public class RenderContext extends RegistryContext<LayoutBlock, DrawContext> {
  /**
   * Wraps a {@link DrawContext} together with a registry dispatcher.
   *
   * @param context The draw context.
   * @param dispatcher The registry's dispatcher (provided by {@link RecursiveRegistry}).
   */
  public RenderContext(
      DrawContext context,
      BiConsumer<LayoutBlock, DrawContext> dispatcher,
      TypedDispatcher<LayoutBlock, DrawContext> typedDispatcher) {
    super(context, dispatcher, typedDispatcher);
  }
}
