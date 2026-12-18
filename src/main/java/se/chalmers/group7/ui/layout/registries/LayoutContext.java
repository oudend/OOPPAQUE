package se.chalmers.group7.ui.layout.registries;

import java.util.Map;
import se.chalmers.group7.ui.common.block.LayoutBlock;
import se.chalmers.group7.ui.layout.Bounds;

public record LayoutContext(Bounds bounds, Map<LayoutBlock, Bounds> storedBounds, boolean fill) {}
