package se.chalmers.group7.core.elements.HelpPopup;

import static com.raylib.Colors.*;

import se.chalmers.group7.core.LayoutManager;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;

public class HelpPopup extends LayoutLayer {
  private static String[] commandStrings = {
    "W - Increase drawing radius",
    "S - Decrease drawing radius",
    "D - Increase opacity",
    "A - Decrease opacity",
    "B - Brush",
    "E - Eraser",
    "H - Pan",
    "G - Fill",
    "V - Move",
    "R - Reset View",
    "Ctrl + S - export image",
    "U - import image",
    "O - Save workspace",
    "L - Load workspace",
    "Ctrl + Z - undo changes",
    "Ctrl + Y - redo changes"
  };

  private static int commandHeight = (24 + 1) * commandStrings.length;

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
            width / 2,
            commandHeight);

    for (String command : commandStrings) {
      TextBlock commandBlock = new TextBlock(command, 24, WHITE);
      popupBlock.addChild(commandBlock);
    }
    super(popupBlock, width / 4, height / 4, width / 2, commandHeight);
  }
}
