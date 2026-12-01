package se.chalmers.group7.core.registries.rendering;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.Strategy;

/**
 * Represents a strategy for rendering a layout block using a rendering context.
 *
 * @param <T> Type of layout block handled by this strategy.
 * @see BaseRenderStrategy
 * @see LayoutRenderRegistry
 */
@FunctionalInterface
public interface RenderStrategy<T extends LayoutBlock> extends Strategy<T, RenderContext> {}
