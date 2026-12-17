package se.chalmers.group7.core.elements.ActionPanel;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.input.MouseAction;

/**
 * A mouse action that invokes a callback with an associated {@link BoxBlock} when the left mouse
 * button is pressed.
 */
public class AActionButton extends MouseAction {

  private final Runnable callback;

  public AActionButton(Runnable callback) {
    this.callback = callback;
  }

  /** Invokes the callback with the associated target block. */
  @Override
  public void onMouseLeftDown() {
    this.callback.run();
  }
}
