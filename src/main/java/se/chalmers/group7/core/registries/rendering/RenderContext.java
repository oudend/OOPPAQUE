package se.chalmers.group7.core.registries.rendering;

/**
 * Execution context containing the position at which a layout block should be rendered.
 *
 * @param xPos Horizontal rendering position.
 * @param yPos Vertical rendering position.
 */
public record RenderContext(int xPos, int yPos) {}
