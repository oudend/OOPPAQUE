package se.chalmers.group7.editor.layerbar.layersettings;

import se.chalmers.group7.common.registries.ContextlessRegistryContext;
import se.chalmers.group7.editor.toolbar.toolbutton.ToolButton;
import se.chalmers.group7.ui.components.box.PropagationStrategy;

/**
 * Provides the observer-polling strategy for {@link ToolButton} instances.
 *
 * @param <T> The type of tool button.
 */
public class LayerSettingsObserver<T extends LayerSettings>
    extends PropagationStrategy<T, ContextlessRegistryContext<T>> {
  /**
   * {@inheritDoc}
   *
   * <p>Polls the tool button's observer before propagating execution to its children.
   *
   * @param layerSettings The tool button whose observer to poll.
   * @param context {@inheritDoc}
   */
  @Override
  public void execute(T layerSettings, ContextlessRegistryContext<T> context) {
    layerSettings.getObserver().poll();
    super.execute(layerSettings, context);
  }
}
