package se.chalmers.group7.core.registries.rendering;

/**
 * Execution context containing the position at which a layout block should be rendered.
 *
 * @param xPos Horizontal global rendering position.
 * @param yPos Vertical global rendering position.
 */
public record DrawContext(int xPos, int yPos) {
  public DrawContext() {
    this(0, 0);
  }
}
