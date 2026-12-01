package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import com.raylib.Raylib.Texture;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;
import org.bytedeco.javacpp.BytePointer;
import se.chalmers.group7.core.canvas.RaylibCanvas;
import se.chalmers.group7.core.layers.PixelLayer;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.OpacityAdjustable;
import se.chalmers.group7.core.tools.Resizable;
import se.chalmers.group7.core.tools.Tool;
import se.chalmers.group7.core.ui.controller.Input;
import se.chalmers.group7.core.ui.model.Action;
import se.chalmers.group7.core.workspace.Workspace;

/**
 * handles inputs for a canvas by modifying a workspace.
 *
 * @see CanvasBlock
 * @see Workspace
 */
public class ACanvasInput implements Action {
  private final CanvasBlock canvas;
  private final Workspace workspace;

  // for using pan tool by holding space
  private boolean isSpaceDown = false;
  private String toolBeforePan = "brush"; // default is brush
  private String selectedTool = "brush";

  /**
   * @param canvas the accompanying canvas whose actions this class is attached to.
   * @param workspace the workspace model to modify.
   * @see CanvasBlock
   * @see Workspace
   */
  public ACanvasInput(CanvasBlock canvas, Workspace workspace) {
    this.canvas = canvas;
    this.workspace = workspace;
  }

  /**
   * opens a dialog for selecting a save location and saves the current workspace rendered to a png
   * at that location.
   */
  private void saveFile() {
    Texture render = canvas.getWorkspaceRender();

    Raylib.Image image = LoadImageFromTexture(render);

    FileDialog dialog = new FileDialog((Frame) null, "Save PNG Image", FileDialog.SAVE);

    dialog.setFile("image.png");
    dialog.setVisible(true);

    ImageFlipVertical(image);

    if (dialog.getFile() != null) {
      String directory = dialog.getDirectory();
      String filename = dialog.getFile();

      File outputFile = new File(directory, filename);

      System.out.println("Save to: " + outputFile.getAbsolutePath());

      ExportImage(image, outputFile.getAbsolutePath());
    } else {
      System.out.println("Save cancelled.");
    }

    UnloadImage(image);
  }

  /**
   * opens a dialog for adding an image and adds it to the workspace as a PixelLayer.
   *
   * @see PixelLayer
   * @see Workspace
   */
  private void addImage() {
    FileDialog dialog = new FileDialog((Frame) null, "Select Image", FileDialog.LOAD);

    dialog.setFile("*.png;*.jpg;*.jpeg;*.bmp;*.gif;*.qoi;*.tga;*.psd;*.hdr;*.pic");
    dialog.setVisible(true);

    if (dialog.getFile() != null) {
      String directory = dialog.getDirectory();
      String filename = dialog.getFile();

      File inputFile = new File(directory, filename);

      String name = inputFile.getName();
      String extension = name.substring(name.lastIndexOf('.'));

      System.out.println("Loading image: " + inputFile.getAbsolutePath());

      try {
        byte[] data = Files.readAllBytes(inputFile.toPath());
        Raylib.Image image = LoadImageFromMemory(extension, new BytePointer(data), data.length);

        workspace.addLayer(new PixelLayer(RaylibCanvas.fromImage(image)));
      } catch (Exception e) {
        System.out.println("Unable to read image: " + inputFile.getAbsolutePath());
      }
    } else {
      System.out.println("Image selection cancelled.");
    }
  }

  /**
   * modifies the zoom of the camera by the given delta and zooms around the center of the canvas.
   * Ensures reasonable minimum and maximum zoom values.
   *
   * @param delta the negative/positive delta value to modify the zoom value of the camera by.
   */
  private void modifyZoom(float delta) {
    Camera camera = workspace.getCamera();

    // base zoom level required to contain entire workspace
    float baseZoom =
        Math.min(
            (float) canvas.getWidth() / (float) workspace.getWidth(),
            (float) canvas.getHeight() / (float) workspace.getHeight());

    float minZoom = baseZoom / 5f; // enough to zoom out 5 times from the base zoom level.
    // could potentially be configurable in the future but I find 5f to be a sensible default.

    // perfect zoom to contain at least exactly 1 pixel in the canvas, accounting for aspect ratio
    float maxZoom = Math.min(canvas.getWidth(), canvas.getHeight());

    camera.zoomAt(
        (canvas.getWidth()) / 2f,
        (canvas.getHeight()) / 2f,
        Math.clamp( // multiplied by camera.getZoom() so the zoom appears linear visually.
            camera.getZoom() + delta * 0.1f * camera.getZoom(), minZoom, maxZoom));

    canvas
        .render(); // right now this is the only way to update the screen, it is not happening on an
    // interval.
    // but rather every time the input changes, it works for now at least.

    // the reason it is not happening on an interval is because raylib does not support nested
    // rendering to textures so the rendering needs to be handled outside of the canvas:s draw()
    // function. In the future this will probably be fixed by introducing a stack based api for
    // texture handling and so this is just a temporary solution.
  }

  @Override
  public void executeAction(Input input) {
    panWithSpace();

      if (!isSpaceDown) {
          if (input.keyCodes().contains(KEY_B)) {
            selectTool("brush");
          } else if (IsKeyPressed(KEY_E)) {
            selectTool("eraser");
          } else if (IsKeyPressed(KEY_H)) {
            selectTool("pan");
          } else if (IsKeyPressed(KEY_G)) {
            selectTool("paint_bucket");
          } else if (IsKeyPressed(KEY_V)) {
            selectTool("move");
          } else if (IsKeyPressed(KEY_R)) {
            canvas.resetView(workspace);
          } else if (IsKeyDown(KEY_LEFT_CONTROL) && input.keyCodes().contains(KEY_S)) {
            saveFile();
          } else if (input.keyCodes().contains(KEY_L)) {
            addImage();
          }
      }

      Tool activeTool = workspace.getActiveTool();

    if (activeTool instanceof Resizable adjustable) {
      if (IsKeyDown(KEY_W)) {
        adjustable.increaseSize(5f);
      } else if (IsKeyDown(KEY_S)) {
        adjustable.decreaseSize(5f);
      }
    }

    if (activeTool instanceof OpacityAdjustable adjustable) {
      if (IsKeyDown(KEY_D)) {
        adjustable.increaseOpacity(0.05f);
      } else if (IsKeyDown(KEY_A)) {
        adjustable.decreaseOpacity(0.05f);
      }
    }

    workspace.handleToolInput(input);

    if (IsKeyDown(KEY_LEFT_CONTROL) && IsKeyPressed(KEY_Z)) {
      workspace.undo();
    }

    if (IsKeyDown(KEY_LEFT_CONTROL) && IsKeyPressed(KEY_Y)) {
      workspace.redo();
    }

    modifyZoom(GetMouseWheelMoveV().y() + GetMouseWheelMoveV().x());
  }

  private void selectTool(String name) {
      selectedTool = name;
      workspace.selectTool(name);
  }

  private void panWithSpace() {
    if (!isSpaceDown && IsKeyPressed(KEY_SPACE)) {
      isSpaceDown = true;
      toolBeforePan = selectedTool;
      workspace.selectTool("pan");
    }

    if (isSpaceDown && IsKeyReleased(KEY_SPACE)) {
      isSpaceDown = false;
      workspace.selectTool(toolBeforePan);
    }
  }
}
