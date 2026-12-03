package se.chalmers.group7.core.elements.BoxBlock;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.RegistryContext;
import se.chalmers.group7.core.registries.Strategy;

public class PropogationStrategy<T extends BoxBlock, C extends RegistryContext>
    implements Strategy<T, C> {
  @Override
  public void execute(T block, C c) {
    for (LayoutBlock child : block.children) {
      c.executeFromRegistry(child, c.getContext());
    }
  }
}
