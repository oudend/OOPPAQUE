package se.chalmers.group7.core.elements.BoxBlock;

import static com.raylib.Colors.BLANK;

import com.raylib.Raylib.Color;

/**
 * Defines the layout and appearance properties of a {@link BoxBlock}.
 *
 * <p>Margins and padding are applied symmetrically along their respective axes, while the border
 * size is applied uniformly to all four sides.
 *
 * <p>By default, children are arranged horizontally, the background and border are transparent, and
 * all margins, padding, and border sizes are zero.
 *
 * <p>All setters return this instance to support method chaining.
 *
 * @see BoxBlock
 * @see Direction
 */
public class BoxProperties {
  private Direction direction = Direction.row;

  private Fill fill = Fill.start;
  private Align align = Align.start;

  private Color color = BLANK;

  private int borderSize = 0;
  private Color borderColor = BLANK;

  private int marginX = 0;
  private int marginY = 0;

  private int paddingX = 0;
  private int paddingY = 0;

  private boolean allowOverflow = false;

  /**
   * Returns the direction in which child blocks are arranged.
   *
   * @return The layout direction.
   */
  public Direction getDirection() {
    return direction;
  }

  /**
   * Sets the direction in which child blocks are arranged.
   *
   * @param direction The layout direction.
   * @return This instance.
   */
  public BoxProperties setDirection(Direction direction) {
    this.direction = direction;
    return this;
  }

  public Fill getFill() {
    return fill;
  }

  public BoxProperties setFill(Fill fill) {
    this.fill = fill;
    return this;
  }

  public Align getAlign() {
    return align;
  }

  public BoxProperties setAlign(Align align) {
    this.align = align;
    return this;
  }

  /**
   * Returns the background color of the box.
   *
   * @return The background color.
   */
  public Color getColor() {
    return color;
  }

  /**
   * Sets the background color of the box.
   *
   * @param color The background color.
   * @return This instance.
   */
  public BoxProperties setColor(Color color) {
    this.color = color;
    return this;
  }

  /**
   * Returns the thickness of the border on each side of the box.
   *
   * @return The border thickness.
   */
  public int getBorderSize() {
    return borderSize;
  }

  /**
   * Sets the thickness of the border uniformly on all sides of the box.
   *
   * @param borderSize The border thickness.
   * @return This instance.
   */
  public BoxProperties setBorderSize(int borderSize) {
    this.borderSize = borderSize;
    return this;
  }

  /**
   * Returns the color of the border.
   *
   * @return The border color.
   */
  public Color getBorderColor() {
    return borderColor;
  }

  /**
   * Sets the color of the border.
   *
   * @param borderColor The border color.
   * @return This instance.
   */
  public BoxProperties setBorderColor(Color borderColor) {
    this.borderColor = borderColor;
    return this;
  }

  /**
   * Returns the margin on each horizontal side of the box.
   *
   * @return The horizontal margin.
   */
  public int getMarginX() {
    return marginX;
  }

  /**
   * Sets the margin on both the left and right sides of the box.
   *
   * @param marginX The horizontal margin.
   * @return This instance.
   */
  public BoxProperties setMarginX(int marginX) {
    this.marginX = marginX;
    return this;
  }

  /**
   * Returns the margin on each vertical side of the box.
   *
   * @return The vertical margin.
   */
  public int getMarginY() {
    return marginY;
  }

  /**
   * Sets the margin on both the top and bottom sides of the box.
   *
   * @param marginY The vertical margin.
   * @return This instance.
   */
  public BoxProperties setMarginY(int marginY) {
    this.marginY = marginY;
    return this;
  }

  /**
   * Returns the padding on each horizontal side of the content area.
   *
   * @return The horizontal padding.
   */
  public int getPaddingX() {
    return paddingX;
  }

  /**
   * Sets the padding on both the left and right sides of the content area.
   *
   * @param paddingX The horizontal padding.
   * @return This instance.
   */
  public BoxProperties setPaddingX(int paddingX) {
    this.paddingX = paddingX;
    return this;
  }

  /**
   * Returns the padding on each vertical side of the content area.
   *
   * @return The vertical padding.
   */
  public int getPaddingY() {
    return paddingY;
  }

  /**
   * Sets the padding on both the top and bottom sides of the content area.
   *
   * @param paddingY The vertical padding.
   * @return This instance.
   */
  public BoxProperties setPaddingY(int paddingY) {
    this.paddingY = paddingY;
    return this;
  }

  public boolean isOverflowAllowed() {
    return allowOverflow;
  }

  public BoxProperties setAllowOverflow(boolean allowOverflow) {
    this.allowOverflow = allowOverflow;
    return this;
  }
}
