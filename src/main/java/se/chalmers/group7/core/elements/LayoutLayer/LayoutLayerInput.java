package se.chalmers.group7.core.elements.LayoutLayer;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlockInput;
import se.chalmers.group7.core.registries.input.InputStrategyContext;

/** Provides the input-handling strategy for {@link LayoutLayer} instances. */
public class LayoutLayerInput extends LayoutBlockInput<LayoutLayer> {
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
    super.execute(layer, context);
    context.executeFromRegistry(layer.getRoot(), context.getContext());
  }
}
