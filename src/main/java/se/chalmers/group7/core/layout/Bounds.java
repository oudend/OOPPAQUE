package se.chalmers.group7.core.layout;

/**
 * @param x
 * @param y
 * @param width
 * @param height
 */
public record Bounds(int x, int y, int width, int height) {
  /**
   * @param x
   * @param y
   * @return
   */
  public boolean isInside(int x, int y) {
    return !(x < this.x || y < this.y || x > this.x + this.width || y > this.y + this.height);
  }

  public Bounds cut(Bounds other) {
    int left = Math.max(this.x, other.x);
    int top = Math.max(this.y, other.y);
    int right = Math.min(this.x + this.width, other.x + other.width);
    int bottom = Math.min(this.y + this.height, other.y + other.height);

    // No intersection
    if (left >= right || top >= bottom) {
      return this;
    }

    boolean fullWidth = left == this.x && right == this.x + this.width;
    boolean fullHeight = top == this.y && bottom == this.y + this.height;

    // Completely encapsulated
    if (fullWidth && fullHeight) {
      return new Bounds(0, 0, 0, 0);
    }

    if (fullWidth) {
      // Cut from the top
      if (top == this.y) {
        return new Bounds(this.x, bottom, this.width, this.y + this.height - bottom);
      }

      // Cut from the bottom
      if (bottom == this.y + this.height) {
        return new Bounds(this.x, this.y, this.width, top - this.y);
      }
    }

    if (fullHeight) {
      // Cut from the left
      if (left == this.x) {
        return new Bounds(right, this.y, this.x + this.width - right, this.height);
      }

      // Cut from the right
      if (right == this.x + this.width) {
        return new Bounds(this.x, this.y, left - this.x, this.height);
      }
    }

    // The remaining shape is not a single rectangle
    return this;
  }
}
