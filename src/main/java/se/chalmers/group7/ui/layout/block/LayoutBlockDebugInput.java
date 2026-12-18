package se.chalmers.group7.ui.layout.block;

import static com.raylib.Colors.PINK;
import static com.raylib.Raylib.DrawRectangleLines;

import se.chalmers.group7.ui.input.registries.InputStrategyContext;
import se.chalmers.group7.ui.layout.Bounds;

public class LayoutBlockDebugInput<T extends LayoutBlock> extends LayoutBlockInput<T> {
  @Override
  public void execute(T block, InputStrategyContext context) {
    super.execute(block, context);

    Bounds bounds = context.getContext().getStoredBounds().apply(block);
    DrawRectangleLines(bounds.x(), bounds.y(), bounds.width(), bounds.height(), PINK);
  }
}
