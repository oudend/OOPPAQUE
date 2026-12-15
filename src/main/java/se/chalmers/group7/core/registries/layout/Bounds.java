package se.chalmers.group7.core.registries.layout;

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
    return !(x < this.x || y < this.y || x > this.x + this.width || y > y + this.width);
  }
}
