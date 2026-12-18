package se.chalmers.group7.core.registries.input;

import java.util.function.Function;
import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.ui.layout.Bounds;
import se.chalmers.group7.ui.layout.block.LayoutBlock;

public record InputContext(Input input, Function<LayoutBlock, Bounds> getStoredBounds) {}
