package se.chalmers.group7.core.elements.BoxBlock;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.layout.Bounds;

/**
 * A container block that arranges child layout blocks sequentially along a horizontal or vertical
 * axis.
 *
 * <p>The arrangement and appearance of the block are defined by its associated {@link
 * BoxProperties}, including direction, margin, border, and padding.
 *
 * @see BoxProperties
 * @see BoxBlockRenderer
 * @see BoxBlockInput
 */
public class BoxBlock extends LayoutBlock {
  List<LayoutBlock> children;
  BoxProperties properties;

  /**
   * Constructs an empty box block with the given properties and dimensions.
   *
   * @param properties The properties of the block.
   * @param width The total width of the block.
   * @param height The total height of the block.
   */
  public BoxBlock(BoxProperties properties, int width, int height) {
    children = new ArrayList<>();
    this.properties = properties;
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the input position along the layout axis, relative to the origin of the content area.
   *
   * <p>The horizontal position is used for row layouts and the vertical position for column
   * layouts. The corresponding margin, border size, and padding are subtracted from the position.
   *
   * @param input The input relative to the origin of this block.
   * @return The input position along the layout axis.
   */
  int getInputPos(Input input) {
    if (properties.getDirection() == Direction.row) {
      return input.xPos()
          - properties.getMarginX()
          - properties.getBorderSize()
          - properties.getPaddingX();
    } else {
      return input.yPos()
          - properties.getMarginY()
          - properties.getBorderSize()
          - properties.getPaddingY();
    }
  }

  /**
   * Computes the positions of the child blocks relative to the origin of the content area.
   *
   * <p>Each position is represented by a list containing the horizontal and vertical coordinates,
   * respectively. Positions are computed sequentially using the dimensions of the preceding
   * children along the layout axis.
   *
   * @return The child positions in layout order.
   */
  List<List<Integer>> getChildPositions() {
    List<List<Integer>> positions = new ArrayList<>();

    int currentX = 0;
    int currentY = 0;

    for (LayoutBlock child : children) {
      positions.add(List.of(currentX, currentY));

      if (properties.getDirection() == Direction.row) {
        currentX += child.getWidth();
      } else {
        currentY += child.getHeight();
      }
    }

    return positions;
  }

  /**
   * Appends a child block to the end of the layout.
   *
   * @param child The child block to add.
   */
  public void addChild(LayoutBlock child) {
    children.add(child);
  }

  /**
   * Removes the first occurrence of the specified child block. If the block is not a child, this
   * method has no effect.
   *
   * @param child The child block to remove.
   */
  public void removeChild(LayoutBlock child) {
    children.remove(child);
  }

  /**
   * Determines whether a position lies outside the outer bounds of the box, excluding its margin.
   *
   * <p>The minimum bounds are inclusive and the maximum bounds are exclusive.
   *
   * @param xPos The horizontal position relative to this block.
   * @param yPos The vertical position relative to this block.
   * @return {@code true} if the position is outside the outer bounds.
   */
  boolean isOutsideOuterBounds(int xPos, int yPos) {
    return xPos < properties.getMarginX()
        || yPos < properties.getMarginY()
        || xPos >= width - properties.getMarginX()
        || yPos >= height - properties.getMarginY();
  }

  /**
   * Determines whether a position lies strictly within the inner bounds of the box, excluding its
   * margin and border.
   *
   * <p>The inner bounds include the padding area. Positions on the boundary itself are excluded.
   *
   * @param xPos The horizontal position relative to this block.
   * @param yPos The vertical position relative to this block.
   * @return {@code true} if the position is within the inner bounds.
   */
  boolean isInInnerBounds(int xPos, int yPos) {
    return xPos > properties.getMarginX() + properties.getBorderSize()
        && yPos > properties.getMarginY() + properties.getBorderSize()
        && xPos < width - (properties.getMarginX() + properties.getBorderSize())
        && yPos < height - (properties.getMarginY() + properties.getBorderSize());
  }

  /**
   * Returns the number of child blocks.
   *
   * @return The number of children.
   */
  int getChildCount() {
    return children.size();
  }

  /**
   * Returns the direction in which child blocks are arranged.
   *
   * @return The layout direction.
   */
  Direction getDirection() {
    return properties.getDirection();
  }

  /**
   * Returns the child block at the specified index in layout order.
   *
   * @param index The zero-based index of the child.
   * @return The child block at the specified index.
   * @throws IndexOutOfBoundsException If the index is out of bounds.
   */
  LayoutBlock getChildAtIndex(int index) {
    return children.get(index);
  }

  /**
   * Returns the associated box properties.
   *
   * <p>The returned properties are mutable, and modifications affect the properties of this block
   * directly.
   *
   * @return The properties of the block.
   */
  public BoxProperties getProperties() {
    return properties;
  }

  /**
   * Returns the child blocks in layout order.
   *
   * <p>The returned list is the underlying mutable list of children.
   *
   * @return The list of child blocks.
   */
  public List<LayoutBlock> getChildren() {
    return children;
  }

  Bounds contentBounds(Map<LayoutBlock, Bounds> storedBounds) {
    Bounds bounds = storedBounds.get(this);
    return new Bounds(
        bounds.x() + getProperties().getMarginX(),
        bounds.y() + getProperties().getMarginY(),
        bounds.width() - 2 * getProperties().getMarginX(),
        bounds.height() - 2 * getProperties().getMarginY());
  }
}
