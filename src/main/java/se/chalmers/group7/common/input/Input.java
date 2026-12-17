package se.chalmers.group7.common.input;

import java.util.Map;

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
    InputType type,
    int clickedX,
    int clickedY,
    int xPos,
    int yPos,
    int globalX,
    int globalY,
    Map<Integer, Button> keys,
    float deltaX,
    float deltaY,
    float frameTime,
    float scroll,
    Button mouseLeft,
    Button mouseRight,
    Button mouseMiddle) {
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
        type,
        clickedX,
        clickedY,
        this.globalX - x,
        this.globalY - y,
        globalX,
        globalY,
        keys,
        deltaX,
        deltaY,
        frameTime,
        scroll,
        mouseLeft,
        mouseRight,
        mouseMiddle);
  }
}
