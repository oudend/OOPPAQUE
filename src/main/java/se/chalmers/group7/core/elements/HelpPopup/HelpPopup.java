package se.chalmers.group7.core.elements.HelpPopup;

import static com.raylib.Colors.*;

import java.util.Arrays;
import se.chalmers.group7.core.LayoutManager;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;

/** Represents a popup layer displaying the available keyboard shortcuts. */
public class HelpPopup extends LayoutLayer {

  private static final String[] commandStrings = {
    "W - Increase drawing radius",
    "S - Decrease drawing radius",
    "D - Increase opacity",
    "A - Decrease opacity",
    "B - Brush",
    "E - Eraser",
    "L - Line",
    "H - Pan",
    "G - Fill",
    "V - Move",
    "R - Reset View",
    "Ctrl + S - export image",
    "U - import image",
    "O - Save workspace",
    "L - Load workspace",
    "Ctrl + Z - undo changes",
    "Ctrl + Y - redo changes",
    "Arrow down/up while hovering layers - layer reordering"
  };

  private static final int fontSize = 24;

  private static final int commandHeight = (fontSize + 1) * commandStrings.length;

  private static final int commandWidth =
      Arrays.stream(commandStrings).mapToInt(String::length).max().orElse(0) * (13);

  /**
   * Constructs a help popup centered within the given dimensions.
   *
   * @param layoutManager Unused.
   * @param popUp Unused.
   * @param width The width of the available area.
   * @param height The height of the available area.
   */
  public HelpPopup(LayoutManager layoutManager, LayoutLayer popUp, int width, int height) {
    BoxBlock popupBlock =
        new BoxBlock(
            new BoxProperties()
                .setColor(DARKGRAY)
                .setBorderSize(2)
                .setBorderColor(WHITE)
                .setDirection(Direction.column)
                .setPaddingX(8)
                .setPaddingY(4),
            commandWidth,
            commandHeight);

    for (String command : commandStrings) {
      TextBlock commandBlock = new TextBlock(command, fontSize, WHITE);
      popupBlock.addChild(commandBlock);
    }
    super(popupBlock, width / 4, height / 4, commandWidth, commandHeight);
  }
}
