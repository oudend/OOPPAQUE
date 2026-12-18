package se.chalmers.group7.editor.layerbar.layercontrols;

import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.ColorAlpha;

import com.raylib.Raylib;
import java.io.IOException;
import java.io.InputStream;
import se.chalmers.group7.editor.toolbar.ToolBar;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxProperties;
import se.chalmers.group7.ui.components.box.Direction;
import se.chalmers.group7.ui.components.image.ImageBlock;
import se.chalmers.group7.viewport.workspace.Workspace;
import se.chalmers.group7.ui.input.MouseAction;

public class LayerControls extends BoxBlock {
  private Raylib.Image loadImage(String name, String extension, boolean flip) {
    try (InputStream input = ToolBar.class.getClassLoader().getResourceAsStream(name + extension)) {

      if (input == null) {
        throw new RuntimeException("Could not find " + name + extension);
      }

      byte[] imageBytes = input.readAllBytes();

      Raylib.Image image = Raylib.LoadImageFromMemory(extension, imageBytes, imageBytes.length);

      if (flip) Raylib.ImageFlipVertical(image);

      return image;
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Constructs an empty box block with the given properties and dimensions.
   *
   * @param width The total width of the block.
   * @param height The total height of the block.
   */
  public LayerControls(Workspace workspace, int width, int height) {
    super(
        new BoxProperties().setDirection(Direction.row).setColor(ColorAlpha(WHITE, 0.75f)),
        width,
        height);

    //    var addButton = new TextBlock("+", height, BLACK);
    //    var removeButton = new TextBlock("-", height, BLACK);
    //    var swapUp = new TextBlock("↑", height, BLACK);
    //    var swapDown = new TextBlock("↓", height, BLACK);

    var addButton =
        new ImageBlock(
            loadImage("layerControls/addLayer", ".png", true), new BoxProperties(), height, height);
    var removeButton =
        new ImageBlock(
            loadImage("layerControls/removeLayer", ".png", true),
            new BoxProperties(),
            height,
            height);
    var swapUp =
        new ImageBlock(
            loadImage("layerControls/arrow-up", ".png", true), new BoxProperties(), height, height);
    var swapDown =
        new ImageBlock(
            loadImage("layerControls/arrow-up", ".png", false),
            new BoxProperties(),
            height,
            height);

    addButton.addAction(new AAddLayer(workspace));
    removeButton.addAction(new ARemoveLayer(workspace));

    swapUp.addAction(
        new MouseAction() {
          @Override
          protected void onMouseLeftDown() {
            LayerControlsUtils.swapUp(workspace);
          }
        });

    swapDown.addAction(
        new MouseAction() {
          @Override
          protected void onMouseLeftDown() {
            LayerControlsUtils.swapDown(workspace);
          }
        });

    // Left group: add and remove
    var layerGroup =
        new BoxBlock(new BoxProperties().setDirection(Direction.row), height * 2 + 4, height);

    layerGroup.addChild(addButton);
    layerGroup.addChild(new BoxBlock(new BoxProperties(), 4, height));
    layerGroup.addChild(removeButton);

    // Right group: swap up and down
    var swapGroup =
        new BoxBlock(new BoxProperties().setDirection(Direction.row), height * 2 + 4, height);

    swapGroup.addChild(swapUp);
    swapGroup.addChild(new BoxBlock(new BoxProperties(), 4, height));
    swapGroup.addChild(swapDown);

    // Add both groups to parent with 16px gap
    addChild(layerGroup);
    addChild(new BoxBlock(new BoxProperties(), 16, height));
    addChild(swapGroup);
  }
}
