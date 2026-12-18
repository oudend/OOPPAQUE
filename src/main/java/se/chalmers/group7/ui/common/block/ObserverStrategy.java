package se.chalmers.group7.ui.common.block;

import se.chalmers.group7.common.registries.RegistryContext;
import se.chalmers.group7.common.registries.Strategy;

public class ObserverStrategy<T extends LayoutBlock, C extends RegistryContext>
    implements Strategy<T, C> {
  @Override
  public void execute(T block, C c) {
    block.observer.poll();
  }
}
