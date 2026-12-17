package se.chalmers.group7.core.elements.BoxBlock;

/**
 * Defines the direction in which child blocks are arranged within a {@link BoxBlock}.
 *
 * @see BoxProperties
 */
public enum Direction {
  /** Arranges children horizontally, from left to right. */
  row,

  /** Arranges children vertically, from top to bottom. */
  column;

  public Direction other() {
    return switch (this) {
      case row -> column;
      case column -> row;
    };
  }
}
