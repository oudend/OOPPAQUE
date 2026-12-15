package se.chalmers.group7.core.elements.SrollBox;

import static com.raylib.Raylib.GetMouseWheelMove;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Input;

/** A scrollable {@link BoxBlock}. */
public class ScrollBox extends BoxBlock {
  private float scrollPosition = 0;

  // would be cool to calculate these dynamically based on the box's children
  private final int minScroll;
  private final int maxScroll;

  /**
   * Creates a ScrollBox with a specified set of properties, width, height, and a min, and max
   * scroll position. The min/max scroll positions limit how far up/down or left/right you can
   * scroll inside the box.
   *
   * @param properties The properties of the block.
   * @param width The total width of the block.
   * @param height The total height of the block.
   * @param minScroll The minimum scroll position.
   * @param maxScroll The maximum scroll position.
   */
  public ScrollBox(BoxProperties properties, int width, int height, int minScroll, int maxScroll) {
    super(properties, width, height);

    this.minScroll = minScroll;
    this.maxScroll = maxScroll;

    this.addAction(
        new Action() {
          @Override
          public void executeAction(Input input) {
            scrollPosition = Math.clamp(scrollPosition + GetMouseWheelMove(), minScroll, maxScroll);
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
