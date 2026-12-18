package se.chalmers.group7.ui.rendering.registries;

import java.util.Map;
import se.chalmers.group7.ui.layout.Bounds;
import se.chalmers.group7.ui.common.block.LayoutBlock;

/** Execution context containing the position at which a layout block should be rendered. */
public record DrawContext(Map<LayoutBlock, Bounds> storedBounds) {}
