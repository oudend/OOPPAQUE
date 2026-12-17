package se.chalmers.group7.ui.layout.registries;

import se.chalmers.group7.common.registries.RecursiveRegistry;
import se.chalmers.group7.ui.layout.block.LayoutBlock;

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
