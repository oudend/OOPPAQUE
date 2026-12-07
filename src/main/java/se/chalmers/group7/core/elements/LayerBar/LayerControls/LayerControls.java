package se.chalmers.group7.core.elements.LayerBar.LayerControls;

import static com.raylib.Colors.BLACK;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;
import se.chalmers.group7.core.workspace.Workspace;

public class LayerControls extends BoxBlock {
  /**
   * Constructs an empty box block with the given properties and dimensions.
   *
   * @param width The total width of the block.
   * @param height The total height of the block.
   */
  public LayerControls(Workspace workspace, int width, int height) {
    super(new BoxProperties().setDirection(Direction.row), width, height);

    var addButton = new TextBlock("+", height, BLACK);
    var removeButton = new TextBlock("-", height, BLACK);

    addButton.addAction(new AAddLayer(workspace));
    removeButton.addAction(new ARemoveLayer(workspace));

    addChild(addButton);
    addChild(new BoxBlock(new BoxProperties(), 32, height));
    addChild(removeButton);
  }
}
