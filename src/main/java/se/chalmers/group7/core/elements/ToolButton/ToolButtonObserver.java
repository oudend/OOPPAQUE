package se.chalmers.group7.core.elements.ToolButton;

import se.chalmers.group7.core.elements.BoxBlock.PropogationStrategy;
import se.chalmers.group7.core.registries.observation.ObserverContext;

public class ToolButtonObserver<T extends ToolButton>
    extends PropogationStrategy<T, ObserverContext<T>> {
  @Override
  public void execute(T toolButton, ObserverContext<T> context) {
    toolButton.getObserver().poll();
    super.execute(toolButton, context);
  }
}
