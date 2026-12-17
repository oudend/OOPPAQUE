package se.chalmers.group7.core.elements.SrollBox;

import static com.raylib.Raylib.GetMouseWheelMove;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Input;

/** A scrollable {@link BoxBlock}. */
public class ScrollBox extends BoxBlock {
  private float scrollPosition = 0;
  private final float scrollSpeed;

  // would be cool to calculate these dynamically based on the box's children
  private final int minScroll;
  private final int maxScroll;

  /**
   * Creates a ScrollBox with a specified set of properties, width, height, a min, and max scroll
   * position, and a scroll speed modifier. The min/max scroll positions limit how far up/down or
   * left/right you can scroll inside the box.
   *
   * @param properties The properties of the block.
   * @param width The total width of the block.
   * @param height The total height of the block.
   * @param minScroll The minimum scroll position.
   * @param maxScroll The maximum scroll position.
   * @param scrollSpeed A speed modifier for the scrolling.
   */
  public ScrollBox(
      BoxProperties properties,
      int width,
      int height,
      int minScroll,
      int maxScroll,
      float scrollSpeed) {
    super(properties, width, height);

    properties.setAllowOverflow(true);

    this.minScroll = minScroll;
    this.maxScroll = maxScroll;

    this.scrollSpeed = scrollSpeed;

    this.addAction(
        new Action() {
          @Override
          public void executeAction(Input input) {
            scrollPosition =
                Math.clamp(
                    scrollPosition - GetMouseWheelMove() * scrollSpeed, minScroll, maxScroll);
          }
        });
  }

  /**
   * Getter for the current scroll position inside the scroll box.
   *
   * @return The current scroll position.
   */
  int getScrollPosition() {
    return (int) scrollPosition;
  }
}
