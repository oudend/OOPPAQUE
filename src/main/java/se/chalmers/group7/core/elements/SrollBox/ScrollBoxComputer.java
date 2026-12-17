package se.chalmers.group7.core.elements.SrollBox;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlockComputer;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.layout.Bounds;

public class ScrollBoxComputer<T extends ScrollBox> extends BoxBlockComputer<T> {
  @Override
  protected Bounds calculateChildLayoutBounds(T block, Bounds innerBounds) {
    int scroll = block.getScrollPosition();
    boolean isRow = block.getProperties().getDirection() == Direction.row;

    return new Bounds(
        innerBounds.x() - (isRow ? scroll : 0),
        innerBounds.y() - (isRow ? 0 : scroll),
        innerBounds.width(),
        innerBounds.height());
  }
}
