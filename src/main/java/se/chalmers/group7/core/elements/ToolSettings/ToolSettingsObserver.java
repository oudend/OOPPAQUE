package se.chalmers.group7.core.elements.ToolSettings;

import se.chalmers.group7.core.elements.BoxBlock.PropagationStrategy;
import se.chalmers.group7.core.registries.ContextlessRegistryContext;

public class ToolSettingsObserver<T extends ToolSettings>
    extends PropagationStrategy<T, ContextlessRegistryContext<T>> {
  /**
   * {@inheritDoc}
   *
   * <p>Polls the tool button's observer before propagating execution to its children.
   *
   * @param toolSettings The tool button whose observer to poll.
   * @param context {@inheritDoc}
   */
  @Override
  public void execute(T toolSettings, ContextlessRegistryContext<T> context) {
    toolSettings.getObserver().poll();
    super.execute(toolSettings, context);
  }
}
