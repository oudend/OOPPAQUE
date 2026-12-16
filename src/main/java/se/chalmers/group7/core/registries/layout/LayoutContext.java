package se.chalmers.group7.core.registries.layout;

import java.util.Map;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.layout.Bounds;

public record LayoutContext(Bounds bounds, Map<LayoutBlock, Bounds> storedBounds, boolean fill) {}
