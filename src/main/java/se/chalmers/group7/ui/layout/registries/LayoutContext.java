package se.chalmers.group7.ui.layout.registries;

import java.util.Map;
import se.chalmers.group7.ui.layout.Bounds;
import se.chalmers.group7.ui.layout.block.LayoutBlock;

public record LayoutContext(Bounds bounds, Map<LayoutBlock, Bounds> storedBounds, boolean fill) {}
