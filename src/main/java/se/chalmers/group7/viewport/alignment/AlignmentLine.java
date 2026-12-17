package se.chalmers.group7.viewport.alignment;

import se.chalmers.group7.viewport.tools.move.MoveTool;

/**
 * mathematically infinite line used for aligning layers.
 *
 * @param x x position of line.
 * @param y y position of line.
 * @param type whether line is horizontal or vertical.
 * @see MoveTool
 */
public record AlignmentLine(float x, float y, AlignmentLineType type) {
  public float angle() {
    return type == AlignmentLineType.HORIZONTAL ? 0f : 90f;
  }
}
