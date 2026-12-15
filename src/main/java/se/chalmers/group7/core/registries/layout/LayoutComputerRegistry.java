package se.chalmers.group7.core.registries.layout;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.RecursiveRegistry;

public class LayoutComputerRegistry
    extends RecursiveRegistry<LayoutBlock, LayoutContext, LayoutRegistryContext> {
  public LayoutComputerRegistry(String name) {
    super(name);
  }

  @Override
  protected LayoutRegistryContext createContext(LayoutContext c) {
    return new LayoutRegistryContext(c, this::dispatch);
  }
}
