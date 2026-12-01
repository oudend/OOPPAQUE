package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import se.chalmers.group7.core.canvas.RaylibCanvas;
import se.chalmers.group7.core.elements.CanvasBlock.utils.WorkspaceFile;
import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.layers.PixelLayer;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.OpacityAdjustable;
import se.chalmers.group7.core.tools.Resizable;
import se.chalmers.group7.core.tools.Tool;
import se.chalmers.group7.core.workspace.Workspace;
import se.chalmers.group7.core.workspace.WorkspaceData;

/**
 * handles inputs for a canvas by modifying a workspace.
 *
 * @see CanvasBlock
 * @see Workspace
 */
public class ACanvasInput implements Action {
  private final CanvasBlock canvas;

  /**
   * @param canvas the accompanying canvas whose actions this class is attached to.
   * @param workspace the workspace model to modify.
   * @see CanvasBlock
   * @see Workspace
   */
  public ACanvasInput(CanvasBlock canvas, Workspace workspace) {
    this.canvas = canvas;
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

      System.out.println("Loading image: " + inputFile.getAbsolutePath());

      Raylib.Image image = LoadImage(inputFile.getAbsolutePath());

      canvas.getWorkspace().addLayer(new PixelLayer(RaylibCanvas.fromImage(image)));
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
    Workspace workspace = canvas.getWorkspace();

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
    Workspace workspace = canvas.getWorkspace();

    if (input.keyCodes().contains(KEY_A)) {
      workspace.selectTool("brush");
    } else if (IsKeyPressed(KEY_W)) {
      workspace.selectTool("eraser");
    } else if (IsKeyPressed(KEY_M)) {
      workspace.selectTool("pan");
    } else if (IsKeyPressed(KEY_V)) {
      workspace.selectTool("move");
    } else if (IsKeyPressed(KEY_P)) {
      workspace.selectTool("paint_bucket");
    } else if (IsKeyPressed(KEY_S)) {
      saveFile();
    } else if (input.keyCodes().contains(KEY_U)) {
      addImage();
    } else if (IsKeyPressed(KEY_O)) {
      try {
        WorkspaceFile.saveWorkspace(workspace.getData());
      } catch (IOException e) {
        e.printStackTrace();
      }
    } else if (IsKeyPressed(KEY_L)) {
      try {
        WorkspaceData data = WorkspaceFile.loadWorkspace();

        // probably this should be handled by some object that is above both canvas and ACanvasInput
        // for instance App but App is very WIP anyways.
        canvas.setWorkspaceData(data);
      } catch (IOException e) {
        e.printStackTrace();
        //        throw new RuntimeException(e);
      }
    }

    Tool activeTool = workspace.getActiveTool();

    if (activeTool instanceof Resizable adjustable) {
      if (IsKeyDown(KEY_UP)) {
        adjustable.increaseSize(5f);
      } else if (IsKeyDown(KEY_DOWN)) {
        adjustable.decreaseSize(5f);
      }
    }

    if (activeTool instanceof OpacityAdjustable adjustable) {
      if (IsKeyDown(KEY_RIGHT)) {
        adjustable.increaseOpacity(0.05f);
      } else if (IsKeyDown(KEY_LEFT)) {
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
}
