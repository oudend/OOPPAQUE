package se.chalmers.group7.core.registries.layout;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;

import java.util.Map;

public record LayoutContext(Bounds bounds, Map<LayoutBlock, Bounds> storedBounds) {
}
