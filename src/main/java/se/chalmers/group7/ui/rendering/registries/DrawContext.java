package se.chalmers.group7.ui.rendering.registries;

import java.util.function.Function;
import se.chalmers.group7.ui.common.block.LayoutBlock;
import se.chalmers.group7.ui.layout.Bounds;

/** Execution context containing the position at which a layout block should be rendered. */
public record DrawContext(Function<LayoutBlock, Bounds> getStoredBounds) {}
