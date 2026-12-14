package se.chalmers.group7.core.elements.ColorPicker;

import static com.raylib.Colors.*;

import com.raylib.Raylib.Color;
import java.util.ArrayList;
import java.util.function.Consumer;
import se.chalmers.group7.core.OopaqueColor;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.CanvasBlock.AChangeColor;
import se.chalmers.group7.core.elements.ToolButton.AOnButtonInteraction;
import se.chalmers.group7.core.workspace.WorkspaceManager;

/**
 * Represents a palette of selectable colors from {@link OopaqueColor}. Selecting a color changes
 * the active color of the associated workspace.
 */
public class ColorPalette extends BoxBlock {
  private static final int SWATCH_SIDE = 24;
  private static final int DEFAULT_BORDER_SIZE = 2;
  private static final int INCREASED_BORDER_SIZE = 4;
  private static final int MARGIN_SIZE = 1;
  private static final int ROW_HEIGHT = (2 * SWATCH_SIDE + DEFAULT_BORDER_SIZE) / 2;

  private final ArrayList<BoxBlock> colorBlocks = new ArrayList<>();

  /**
   * Constructs a color palette for the given workspace.
   *
   * @param workspace The workspace whose active color to control.
   * @param width The width available for the palette.
   * @param height The height of the palette.
   * @param padding The vertical padding of the palette.
   */
  public ColorPalette(WorkspaceManager workspaceManager, int width, int height) {
    super(
        new BoxProperties()
            .setColor(LIGHTGRAY)
            .setBorderColor(BLACK)
            .setDirection(Direction.column),
        width,
        height);

    Color[] colors = OopaqueColor.allColors();

    BoxBlock row1 =
        new BoxBlock(new BoxProperties().setDirection(Direction.row), this.width, ROW_HEIGHT);
    BoxBlock row2 =
        new BoxBlock(new BoxProperties().setDirection(Direction.row), this.width, ROW_HEIGHT);

    for (int i = 0; i < colors.length; i++) {
      Color color = colors[i];

      BoxBlock colorBlock =
          new BoxBlock(
              new BoxProperties()
                  .setColor(color)
                  .setBorderColor(BLACK)
                  .setBorderSize(DEFAULT_BORDER_SIZE)
                  .setMarginX(MARGIN_SIZE)
                  .setMarginY(MARGIN_SIZE),
              SWATCH_SIDE,
              SWATCH_SIDE);
      colorBlock.addAction(new AChangeColor(workspaceManager, color));
      colorBlock.addAction(new AOnButtonInteraction(colorBlock, onColorBlockClicked()));
      colorBlocks.add(colorBlock);

      if (i < (colors.length / 2)) {
        row1.addChild(colorBlock);
      } else {
        row2.addChild(colorBlock);
      }
    }

    addChild(row1);
    addChild(row2);
  }

  /**
   * + * Returns a callback that marks the clicked color block as selected by giving it a thicker +
   * * border, and resets the border of every other color block. + * + * @return The callback to run
   * when a color block is clicked. +
   */
  public Consumer<BoxBlock> onColorBlockClicked() {
    return (BoxBlock target) -> {
      for (BoxBlock b : colorBlocks) {
        // if current color is the clicked color
        //  -> make border bigger
        BoxProperties props = b.getProperties();
        if (b == target) {
          props.setBorderSize(INCREASED_BORDER_SIZE);
        } else {
          props.setBorderSize(DEFAULT_BORDER_SIZE);
        }
      }
    };
  }
}
