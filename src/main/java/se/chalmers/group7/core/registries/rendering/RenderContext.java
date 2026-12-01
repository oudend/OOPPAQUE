package se.chalmers.group7.core.registries.rendering;

import java.util.function.BiConsumer;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.RegistryContext;

public class RenderContext extends RegistryContext<LayoutBlock, DrawContext> {
  public RenderContext(DrawContext context, BiConsumer<LayoutBlock, DrawContext> e) {
    super(context, e);
  }
}
