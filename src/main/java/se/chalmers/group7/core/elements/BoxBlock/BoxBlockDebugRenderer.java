package se.chalmers.group7.core.elements.BoxBlock;

import static com.raylib.Colors.RED;
import static com.raylib.Raylib.DrawText;

import java.util.HashMap;
import se.chalmers.group7.core.registries.rendering.RenderContext;

/**
 * Renders a {@link BoxBlock} the same as the ordinary {@link BoxBlockRenderer}, but with additional
 * information.
 *
 * <p>Currently:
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

    DrawText(
        Integer.toString(renders),
        context.getContext().xPos(),
        context.getContext().yPos(),
        12,
        RED);

    renderTimes.put(block, renders);
  }
}
