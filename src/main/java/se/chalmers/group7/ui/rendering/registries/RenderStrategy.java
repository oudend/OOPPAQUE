package se.chalmers.group7.ui.rendering.registries;

import se.chalmers.group7.common.registries.Strategy;
import se.chalmers.group7.ui.layout.block.LayoutBlock;

/**
 * Represents a strategy for rendering a layout block using a rendering context.
 *
 * @param <T> Type of layout block handled by this strategy.
 * @see LayoutRenderRegistry
 */
@FunctionalInterface
public interface RenderStrategy<T extends LayoutBlock> extends Strategy<T, RenderContext> {}
