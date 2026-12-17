package se.chalmers.group7.core.registries.input;

import java.util.Map;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.layout.Bounds;

public record InputContext(Input input, Map<LayoutBlock, Bounds> storedBounds) {}
