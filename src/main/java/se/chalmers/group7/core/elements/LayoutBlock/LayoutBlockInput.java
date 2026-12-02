package se.chalmers.group7.core.elements.LayoutBlock;

import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.registries.input.InputContext;
import se.chalmers.group7.core.registries.input.InputHandlingStrategy;

public class LayoutBlockInput<T extends LayoutBlock> implements InputHandlingStrategy<T> {
  @Override
  public void execute(T block, InputContext context) {
    for (Action a : block.getActions()) {
      a.executeAction(context.getContext());
    }
  }
}
