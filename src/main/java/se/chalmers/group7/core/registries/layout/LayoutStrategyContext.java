package se.chalmers.group7.core.registries.layout;

import java.util.function.BiConsumer;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.RegistryContext;
import se.chalmers.group7.core.registries.TypedDispatcher;

public class LayoutStrategyContext extends RegistryContext<LayoutBlock, LayoutContext> {
  public LayoutStrategyContext(
      LayoutContext context,
      BiConsumer<LayoutBlock, LayoutContext> dispatcher,
      TypedDispatcher<LayoutBlock, LayoutContext> typedDispatcher) {
    super(context, dispatcher, typedDispatcher);
  }
}
