package se.chalmers.group7.core.elements.LayerBar;

import se.chalmers.group7.core.elements.BoxBlock.PropagationStrategy;
import se.chalmers.group7.core.elements.ToolButton.ToolButton;
import se.chalmers.group7.core.registries.ContextlessRegistryContext;

/**
 * Provides the observer-polling strategy for {@link ToolButton} instances.
 *
 * @param <T> The type of tool button.
 */
public class LayerBarObserver<T extends LayerBar>
    extends PropagationStrategy<T, ContextlessRegistryContext<T>> {
  /**
   * {@inheritDoc}
   *
   * <p>Polls the tool button's observer before propagating execution to its children.
   *
   * @param layerBar The tool button whose observer to poll.
   * @param context {@inheritDoc}
   */
  @Override
  public void execute(T layerBar, ContextlessRegistryContext<T> context) {
    layerBar.getObserver().poll();
    super.execute(layerBar, context);
  }
}
