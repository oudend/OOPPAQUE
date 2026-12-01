package se.chalmers.group7.core.registries.input;

import java.util.function.BiConsumer;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.ui.controller.Input;

public record InputContext(Input input, BiConsumer<LayoutBlock, Input> executor) {}
