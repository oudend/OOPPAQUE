package se.chalmers.group7.core.elements.BoxBlock;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.RegistryContext;
import se.chalmers.group7.core.registries.Strategy;

/**
 * A strategy that propagates execution to the children of a {@link BoxBlock}.
 *
 * @param <T> The type of box block.
 * @param <C> The type of registry context.
 */
public class PropagationStrategy<T extends BoxBlock, C extends RegistryContext>
    implements Strategy<T, C> {
  /**
   * {@inheritDoc}
   *
   * <p>Delegates execution to each child of the block without modifying the context.
   *
   * @param block The block whose children to delegate execution to.
   * @param context The registry context.
   */
  @Override
  public void execute(T block, C context) {
    context.executeFromRegistry(LayoutBlock.class, block, context.getContext());
    for (LayoutBlock child : block.children) {
      context.executeFromRegistry(child, context.getContext());
    }
  }
}
