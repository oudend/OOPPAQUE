package se.chalmers.group7.core.registries.layout;

import java.util.function.BiConsumer;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.RegistryContext;

public class LayoutRegistryContext extends RegistryContext<LayoutBlock, LayoutContext> {
  public LayoutRegistryContext(
      LayoutContext context, BiConsumer<LayoutBlock, LayoutContext> dispatcher) {
    super(context, dispatcher);
  }
}
