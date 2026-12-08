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
import se.chalmers.group7.core.workspace.WorkspaceManager;

/**
 * Represents a palette of selectable colors from {@link OopaqueColor}. Selecting a color changes
 * the active color of the associated workspace.
 */
public class ColorPalette extends BoxBlock {
  /**
   * Constructs a color palette for the given workspace.
   *
   * @param workspace The workspace whose active color to control.
   * @param width The width available for the palette.
   * @param height The height of the palette.
   * @param padding The vertical padding of the palette.
   */
  public ColorPalette(WorkspaceManager workspaceManager, int width, int height, int padding) {
    super(
        new BoxProperties()
            .setColor(LIGHTGRAY)
            .setBorderColor(BLACK)
            .setBorderSize(3)
            .setPaddingY(padding)
            .setDirection(Direction.row),
        width,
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
                  .setMarginX(3),
              colorBlockSize + 2 * colorSpacing,
                  colorBlockSize + 2 * colorSpacing);

      colorBlock.addAction(new AChangeColor(workspaceManager, color));

      addChild(colorBlock);
    }
  }
}
