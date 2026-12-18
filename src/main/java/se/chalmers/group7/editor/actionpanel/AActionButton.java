package se.chalmers.group7.editor.actionpanel;

import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.input.MouseAction;

/**
 * A mouse action that invokes a callback with an associated {@link BoxBlock} when the left mouse
 * button is pressed.
 */
public class AActionButton extends MouseAction {

  private final Runnable callback;

  /**
   * Creates the action used by {@link ActionPanel} with a given callback
   *
   * @param callback A callback that is executed when the button is pressed
   */
  public AActionButton(Runnable callback) {
    this.callback = callback;
  }

  /** Invokes the callback with the associated target block. */
  @Override
  public void onMouseLeftDown() {
    this.callback.run();
  }
}
