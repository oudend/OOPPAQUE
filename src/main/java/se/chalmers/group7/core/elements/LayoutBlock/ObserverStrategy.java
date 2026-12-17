package se.chalmers.group7.core.elements.LayoutBlock;

import se.chalmers.group7.core.registries.RegistryContext;
import se.chalmers.group7.core.registries.Strategy;

public class ObserverStrategy<T extends LayoutBlock, C extends RegistryContext>
    implements Strategy<T, C> {
  @Override
  public void execute(T block, C c) {
    block.observer.poll();
  }
}
