package se.chalmers.group7.core.registries.input;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.Strategy;

/**
 * Represents a strategy for handling input on a layout block using the provided input as its
 * execution context.
 *
 * @param <T> Type of layout block handled by this strategy.
 * @see InputHandlingRegistry
 */
@FunctionalInterface
public interface InputHandlingStrategy<T extends LayoutBlock>
    extends Strategy<T, InputStrategyContext> {}
