package se.chalmers.group7.core.elements.LayoutLayer;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.RegistryContext;
import se.chalmers.group7.core.registries.Strategy;

/**
 * A strategy that propagates execution for a {@link LayoutLayer}.
 *
 * @param <T> The type of layout layer.
 * @param <C> The type of registry context.
 */
public class LayerPropagationStrategy<T extends LayoutLayer, C extends RegistryContext>
    implements Strategy<T, C> {
  /**
   * {@inheritDoc}
   *
   * <p>Delegates execution to the root of the layer without modifying the context.
   *
   * @param layer The layer whose root to delegate execution to.
   * @param context The registry context.
   */
  @Override
  public void execute(T layer, C context) {
    context.executeFromRegistry(LayoutBlock.class, layer, context.getContext());
    context.executeFromRegistry(layer.root, context.getContext());
  }
}
