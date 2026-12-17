package se.chalmers.group7.core.elements.LayoutBlock;

import static com.raylib.Colors.PINK;
import static com.raylib.Raylib.DrawRectangleLines;

import se.chalmers.group7.core.layout.Bounds;
import se.chalmers.group7.core.registries.input.InputStrategyContext;

public class LayoutBlockDebugInput<T extends LayoutBlock> extends LayoutBlockInput<T> {
  @Override
  public void execute(T block, InputStrategyContext context) {
    super.execute(block, context);

    Bounds bounds = context.getContext().getStoredBounds().apply(block);
    DrawRectangleLines(bounds.x(), bounds.y(), bounds.width(), bounds.height(), PINK);
  }
}
