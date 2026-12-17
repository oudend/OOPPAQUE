package se.chalmers.group7.ui.rendering.registries;

import java.util.function.BiConsumer;
import se.chalmers.group7.common.registries.RecursiveRegistry;
import se.chalmers.group7.common.registries.RegistryContext;
import se.chalmers.group7.common.registries.TypedDispatcher;
import se.chalmers.group7.ui.layout.block.LayoutBlock;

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
