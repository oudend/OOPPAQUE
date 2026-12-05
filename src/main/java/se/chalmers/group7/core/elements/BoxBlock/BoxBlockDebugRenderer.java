package se.chalmers.group7.core.elements.BoxBlock;

import static com.raylib.Colors.RED;
import static com.raylib.Raylib.DrawText;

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
  private int renderTimes = 0;

  /**
   * Renders a {@link BoxBlock} as defined by {@link BoxBlockRenderer}, with additional information.
   *
   * @param block The block to render.
   * @param context The rendering context.
   */
  @Override
  public void execute(BoxBlock block, RenderContext context) {
    super.execute(block, context);
    DrawText(
        Integer.toString(renderTimes++),
        context.getContext().xPos(),
        context.getContext().yPos(),
        12,
        RED);
  }
}
