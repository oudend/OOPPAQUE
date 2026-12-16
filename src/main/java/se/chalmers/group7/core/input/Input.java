package se.chalmers.group7.core.input;

import java.util.Set;

/**
 * Represents the current input state, including mouse position, mouse movement, pressed keys and
 * mouse button states.
 *
 * @param xPos The horizontal mouse position relative to the current area.
 * @param yPos The vertical mouse position relative to the current area.
 * @param globalX The horizontal mouse position relative to the window.
 * @param globalY The vertical mouse position relative to the window.
 * @param keyCodes The key codes of all currently held keys.
 * @param deltaX The horizontal mouse movement since the previous frame.
 * @param deltaY The vertical mouse movement since the previous frame.
 * @param mouseLeft The state of the left mouse button.
 * @param mouseRight The state of the right mouse button.
 * @param mouseMiddle The state of the middle mouse button.
 */
public record Input(
    int xPos,
    int yPos,
    int globalX,
    int globalY,
    Set<Integer> keyCodes,
    float deltaX,
    float deltaY,
    mouseButton mouseLeft,
    mouseButton mouseRight,
    mouseButton mouseMiddle) {
  /**
   * Creates a new input instance with the local mouse position translated into the coordinate space
   * of the given area.
   *
   * <p>All other input values remain unchanged.
   *
   * @param x The horizontal offset of the area's origin.
   * @param y The vertical offset of the area's origin.
   * @return The input relative to the given area.
   */
  public Input enterArea(int x, int y) {
    return new Input(
        this.globalX - x,
        this.globalY - y,
        globalX,
        globalY,
        keyCodes,
        deltaX,
        deltaY,
        mouseLeft,
        mouseRight,
        mouseMiddle);
  }
}
