package se.chalmers.group7.ui.input.registries;

import java.util.Map;
import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.ui.layout.Bounds;
import se.chalmers.group7.ui.common.block.LayoutBlock;

public record InputContext(Input input, Map<LayoutBlock, Bounds> storedBounds) {}
