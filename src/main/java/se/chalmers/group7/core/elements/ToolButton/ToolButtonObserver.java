package se.chalmers.group7.core.elements.ToolButton;

import se.chalmers.group7.core.elements.BoxBlock.PropagationStrategy;
import se.chalmers.group7.core.registries.ContextlessRegistryContext;

/**
 * Provides the observer-polling strategy for {@link ToolButton} instances.
 *
 * @param <T> The type of tool button.
 */
public class ToolButtonObserver<T extends ToolButton>
    extends PropagationStrategy<T, ContextlessRegistryContext<T>> {
  /**
   * {@inheritDoc}
   *
   * <p>Polls the tool button's observer before propagating execution to its children.
   *
   * @param toolButton The tool button whose observer to poll.
   * @param context {@inheritDoc}
   */
  @Override
  public void execute(T toolButton, ContextlessRegistryContext<T> context) {
    toolButton.getObserver().poll();
    super.execute(toolButton, context);
  }
}
