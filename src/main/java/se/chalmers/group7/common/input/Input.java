package se.chalmers.group7.common.input;

import java.util.Map;

/**
 * Represents an input event, including mouse position, mouse movement, mouse scrolling, mouse
 * button states. pressed keys, and current frame-time.
 *
 * @param type An indicator for what type of input this input event is
 * @param clickedX The horizontal position the input event is sent to
 * @param clickedY The vertical position the input event is sent to
 * @param xPos Relative horizontal position.
 * @param yPos Relative vertical position.
 * @param globalX The horizontal mouse position relative to the window.
 * @param globalY The vertical mouse position relative to the window.
 * @param keys
 * @param deltaX The horizontal mouse movement since the previous frame.
 * @param deltaY The vertical mouse movement since the previous frame.
 * @param frameTime
 * @param scroll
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
