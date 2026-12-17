package se.chalmers.group7.core.registries.rendering;

import java.util.function.Function;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.layout.Bounds;

/** Execution context containing the position at which a layout block should be rendered. */
public record DrawContext(Function<LayoutBlock, Bounds> getStoredBounds) {}
