package se.chalmers.group7.ui.input.registries;

import se.chalmers.group7.common.registries.Strategy;
import se.chalmers.group7.ui.common.block.LayoutBlock;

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
