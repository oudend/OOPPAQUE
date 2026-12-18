package se.chalmers.group7.ui.input.registries;


import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.ui.common.block.LayoutBlock;
import se.chalmers.group7.ui.layout.Bounds;

import java.util.function.Function;

public record InputContext(Input input, Function<LayoutBlock, Bounds> getStoredBounds) {}
