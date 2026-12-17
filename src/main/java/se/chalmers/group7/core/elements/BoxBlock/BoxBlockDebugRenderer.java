package se.chalmers.group7.core.elements.BoxBlock;

import static com.raylib.Colors.YELLOW;
import static com.raylib.Raylib.DrawRectangleLines;

import java.util.HashMap;
import se.chalmers.group7.core.layout.Bounds;
import se.chalmers.group7.core.registries.rendering.RenderContext;

/**
 * Renders a {@link BoxBlock} the same as the ordinary {@link BoxBlockRenderer}, but with additional
 * information.
 *
 * <p>Currently:
 *
 * <ul>
 *   <li>A rectangle showing the box's bounds
 * </ul>
 *
 * <p>Also implemented, but not in use:
 *
 * <ul>
 *   <li>The number of times the element has been re-rendered.
 * </ul>
 */
public class BoxBlockDebugRenderer extends BoxBlockRenderer {
  private static final HashMap<BoxBlock, Integer> renderTimes = new HashMap<>();

  /**
   * Renders a {@link BoxBlock} as defined by {@link BoxBlockRenderer}, with additional information.
   *
   * @param block The block to render.
   * @param context The rendering context.
   */
  @Override
  public void execute(BoxBlock block, RenderContext context) {
    super.execute(block, context);

    int renders = renderTimes.getOrDefault(block, 0) + 1;

    Bounds bounds = context.getContext().getStoredBounds().apply(block);

    // DrawText(Integer.toString(renders), bounds.x(), bounds.y(), 12, RED);

    renderTimes.put(block, renders);

    DrawRectangleLines(bounds.x(), bounds.y(), bounds.width(), bounds.height(), YELLOW);
  }
}
