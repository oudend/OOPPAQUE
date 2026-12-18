package se.chalmers.group7.editor.toolbar.toolbutton;

import java.util.function.Consumer;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.input.MouseAction;

/**
 * A mouse action that invokes a callback with an associated {@link BoxBlock} when the left mouse
 * button is pressed.
 */
public class AOnButtonInteraction extends MouseAction {

  private final Consumer<BoxBlock> onToolChanged;
  private final BoxBlock target;

  /**
   * Creates a button interaction action with the given target and callback.
   *
   * @param target The block to pass to the callback.
   * @param onChange The callback to invoke upon interaction.
   */
  public AOnButtonInteraction(BoxBlock target, Consumer<BoxBlock> onChange) {
    this.target = target;
    this.onToolChanged = onChange;
  }

  /** Invokes the callback with the associated target block. */
  @Override
  public void onMouseLeftDown() {
    this.onToolChanged.accept(target);
  }
}
