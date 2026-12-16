package se.chalmers.group7.core.elements.BoxBlock;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlockComputer;
import se.chalmers.group7.core.registries.layout.LayoutRegistryContext;

public class BoxBlockComputer<T extends BoxBlock> extends LayoutBlockComputer<T> {
  @Override
  public void execute(T block, LayoutRegistryContext context) {}
}
