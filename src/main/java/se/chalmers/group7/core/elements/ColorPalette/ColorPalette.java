package se.chalmers.group7.core.elements.ColorPalette;

import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.LIGHTGRAY;

import com.raylib.Raylib.Color;
import se.chalmers.group7.core.OopaqueColor;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.CanvasBlock.AChangeColor;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.workspace.Workspace;

public class ColorPalette extends BoxBlock {
  public ColorPalette(Workspace workspace, int width, int height, int padding) {
    super(
        new BoxProperties()
            .setColor(LIGHTGRAY)
            .setBorderColor(BLACK)
            .setBorderSize(3)
            .setPaddingY(padding)
            .setDirection(Direction.column),
        59,
        height);

    Color[] colors = OopaqueColor.allColors();

    // trust the process
    int colorBlockSize = (height - 59 - 12) / colors.length;
    int colorSpacing = (width - (colorBlockSize * colors.length)) / (2 * (colors.length - 1));
    for (Color color : colors) {
      LayoutBlock colorBlock =
          new BoxBlock(
              new BoxProperties()
                  .setColor(color)
                  .setBorderColor(BLACK)
                  .setBorderSize(5)
                  .setMarginX(colorSpacing),
              colorBlockSize + 2 * colorSpacing,
              colorBlockSize);

      colorBlock.addAction(new AChangeColor(workspace, color));

      addChild(colorBlock);
    }
  }
}
