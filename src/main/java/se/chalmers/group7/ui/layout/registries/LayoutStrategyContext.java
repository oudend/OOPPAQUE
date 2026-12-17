package se.chalmers.group7.ui.layout.registries;

import java.util.function.BiConsumer;
import se.chalmers.group7.common.registries.RegistryContext;
import se.chalmers.group7.common.registries.TypedDispatcher;
import se.chalmers.group7.ui.layout.block.LayoutBlock;

public class LayoutStrategyContext extends RegistryContext<LayoutBlock, LayoutContext> {
  public LayoutStrategyContext(
      LayoutContext context,
      BiConsumer<LayoutBlock, LayoutContext> dispatcher,
      TypedDispatcher<LayoutBlock, LayoutContext> typedDispatcher) {
    super(context, dispatcher, typedDispatcher);
  }
}
