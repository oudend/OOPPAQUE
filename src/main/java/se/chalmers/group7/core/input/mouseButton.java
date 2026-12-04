package se.chalmers.group7.core.input;

/**
 * A wrapper containing booleans for each mouse button state.
 *
 * @param down True if the button was pressed this frame, otherwise false.
 * @param hold True if the button is being held, otherwise false.
 * @param released True if the button was released this frame, otherwise false.
 */
public record mouseButton(boolean down, boolean hold, boolean released) {}
