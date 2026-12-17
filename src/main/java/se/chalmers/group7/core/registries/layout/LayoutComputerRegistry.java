package se.chalmers.group7.core.registries.layout;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.RecursiveRegistry;

public class LayoutComputerRegistry
    extends RecursiveRegistry<LayoutBlock, LayoutContext, LayoutStrategyContext> {
  public LayoutComputerRegistry(String name) {
    super(name);
  }

  @Override
  protected LayoutStrategyContext createContext(LayoutContext c) {
    return new LayoutStrategyContext(c, this::dispatch, this::dispatchAs);
  }
}
