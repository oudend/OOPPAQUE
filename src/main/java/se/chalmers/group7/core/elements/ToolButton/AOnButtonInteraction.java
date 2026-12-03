package se.chalmers.group7.core.elements.ToolButton;

import java.util.function.Consumer;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.input.MouseAction;

public class AOnButtonInteraction extends MouseAction {

  private final Consumer<BoxBlock> onToolChanged;
  private final BoxBlock target;

  public AOnButtonInteraction(BoxBlock target, Consumer<BoxBlock> onChange) {
    this.target = target;
    this.onToolChanged = onChange;
  }

  @Override
  public void onMouseLeftDown() {
    this.onToolChanged.accept(target);
  }
}
