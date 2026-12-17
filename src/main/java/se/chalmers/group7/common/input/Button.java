package se.chalmers.group7.common.input;

/**
 * A wrapper containing booleans for each button state.
 *
 * @param down True if the button was pressed this frame, otherwise false.
 * @param hold True if the button is being held, otherwise false.
 * @param released True if the button was released this frame, otherwise false.
 */
public record Button(boolean down, boolean hold, boolean released) {
  public Button() {
    this(false, false, false);
  }
}
