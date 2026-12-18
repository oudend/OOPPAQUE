package se.chalmers.group7.core.elements.SrollBox;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.input.InputType;

/** A scrollable {@link BoxBlock}. */
public class ScrollBox extends BoxBlock {
  private float scrollPosition = 0;
  private final float scrollSpeed;

  // would be cool to calculate these dynamically based on the box's children
  private int scrollMargin;
  private int maxScroll;

  /**
   * Creates a ScrollBox with a specified set of properties, width, height, a min, and max scroll
   * position, and a scroll speed modifier. The min/max scroll positions limit how far up/down or
   * left/right you can scroll inside the box.
   *
   * @param properties The properties of the block.
   * @param width The total width of the block.
   * @param height The total height of the block.
   * @param scrollMargin
   * @param scrollSpeed A speed modifier for the scrolling.
   */
  public ScrollBox(
      BoxProperties properties, int width, int height, int scrollMargin, float scrollSpeed) {
    super(properties, width, height);

    properties.setAllowOverflow(true);

    this.scrollMargin = scrollMargin;

    this.scrollSpeed = scrollSpeed;

    this.addAction(
        new Action() {
          @Override
          public void executeAction(Input input) {
            if (input.type() != InputType.normal) return;

            scrollPosition =
                Math.clamp(
                    scrollPosition - input.scroll() * scrollSpeed,
                    -scrollMargin,
                    maxScroll + scrollMargin);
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

  private void calculateMaxScroll() {
    int lastChildPosition =
        this.getChildPositions()
            .getLast()
            .get(this.getProperties().getDirection() == Direction.row ? 0 : 1);

    System.out.println("c0 " + lastChildPosition);

    lastChildPosition +=
        this.getProperties().getDirection() == Direction.row
            ? this.getChildren().getLast().getWidth()
            : this.getChildren().getLast().getHeight();
    maxScroll =
        Math.max(
            0,
            lastChildPosition
                - (getProperties().getDirection() == Direction.row ? getWidth() : getHeight()));

    System.out.println("c1 " + lastChildPosition);
    System.out.println("h " + this.getHeight());
    System.out.println("m " + maxScroll);
  }

  @Override
  public void addChild(LayoutBlock child) {
    super.addChild(child);
    calculateMaxScroll();
  }

  @Override
  public void removeChild(LayoutBlock child) {
    super.removeChild(child);
    calculateMaxScroll();
  }
}
