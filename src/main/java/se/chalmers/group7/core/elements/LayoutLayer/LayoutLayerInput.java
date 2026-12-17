package se.chalmers.group7.core.elements.LayoutLayer;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.input.InputHandlingStrategy;
import se.chalmers.group7.core.registries.input.InputStrategyContext;

/** Provides the input-handling strategy for {@link LayoutLayer} instances. */
public class LayoutLayerInput implements InputHandlingStrategy<LayoutLayer> {
  /**
   * {@inheritDoc}
   *
   * <p>Evaluates the layer's actions and delegates input to its root block without modifying the
   * input coordinates.
   *
   * @param layer The layer whose input to evaluate.
   * @param context {@inheritDoc}
   */
  @Override
  public void execute(LayoutLayer layer, InputStrategyContext context) {
    context.executeFromRegistry(LayoutBlock.class, layer, context.getContext());
    context.executeFromRegistry(layer.getRoot(), context.getContext());
  }
}
