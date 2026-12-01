package se.chalmers.group7.core.registries.input;

import java.util.function.BiConsumer;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.registries.RegistryContext;

public class InputContext extends RegistryContext<LayoutBlock, Input> {
  public InputContext(Input input, BiConsumer<LayoutBlock, Input> e) {
    super(input, e);
  }
}
