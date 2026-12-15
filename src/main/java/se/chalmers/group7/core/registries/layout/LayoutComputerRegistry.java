package se.chalmers.group7.core.registries.layout;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.RecursiveRegistry;

import java.util.HashMap;
import java.util.Map;

public class LayoutComputerRegistry extends RecursiveRegistry<LayoutBlock, LayoutContext, LayoutRegistryContext> {
  private final Map<LayoutBlock, Bounds> storedBounds = new HashMap<>();

  public LayoutComputerRegistry(String name) {
    super(name);
  }

  @Override
  protected LayoutRegistryContext createContext(LayoutContext c) {
    return new LayoutRegistryContext(c, this::dispatch);
  }
}
