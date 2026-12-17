package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import com.raylib.Raylib.Texture;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import se.chalmers.group7.core.canvas.RaylibCanvas;
import se.chalmers.group7.core.elements.CanvasBlock.utils.WorkspaceFile;
import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Button;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.layers.PixelLayer;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.Tool;
import se.chalmers.group7.core.tools.ToolID;
import se.chalmers.group7.core.tools.settings.ToolSettings;
import se.chalmers.group7.core.tools.stroke.CommonStrokeSettings;
import se.chalmers.group7.core.tools.stroke.StrokeTool;
import se.chalmers.group7.core.workspace.Workspace;
import se.chalmers.group7.core.workspace.WorkspaceData;
import se.chalmers.group7.utils.NativeFileDialogs;

/**
 * handles inputs for a canvas by modifying a workspace.
 *
 * @see CanvasBlock
 * @see Workspace
 */
public class ACanvasInput implements Action {
  private static final Button INACTIVE = new Button(false, false, false);

  private final CanvasBlock canvas;
  private boolean cursorOverCanvas = false;

  // for using pan tool by holding space
  private boolean isSpaceDown = false;
  private String toolBeforePan = "brush"; // default is brush

  /**
   * @param canvas the accompanying canvas whose actions this class is attached to.
   * @see CanvasBlock
   * @see Workspace
   */
  public ACanvasInput(CanvasBlock canvas) {
    this.canvas = canvas;
  }

  /**
   * opens a dialog for selecting a save location and saves the current workspace rendered to a png
   * at that location.
   */
  private void saveFile() {
    Texture render = canvas.getWorkspaceRender();

    Raylib.Image image = LoadImageFromTexture(render);
    ImageFlipVertical(image);

    Path file =
        NativeFileDialogs.showDialog(NativeFileDialogs.DialogType.SAVE, "image", List.of("png"));

    //    FileDialog dialog = new FileDialog((Frame) null, "Save PNG Image", FileDialog.SAVE);

    //    dialog.setFile("image.png");
    //    dialog.setVisible(true);

    if (file != null) { // dialog.getFile() != null) {
      //      String directory = dialog.getDirectory();
      //      String filename = dialog.getFile();
      //
      //      File outputFile = new File(directory, filename);

      File outputFile = file.toFile();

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
    //    FileDialog dialog = new FileDialog((Frame) null, "Select Image", FileDialog.LOAD);

    Path file =
        NativeFileDialogs.showDialog(
            NativeFileDialogs.DialogType.OPEN,
            "image",
            List.of("png", "jpg", "jpeg", "bmp", "gif", "qoi", "tga", "psd", "hdr", "pic"));

    //    dialog.setFile("*.png;*.jpg;*.jpeg;*.bmp;*.gif;*.qoi;*.tga;*.psd;*.hdr;*.pic");
    //    dialog.setVisible(true);

    if (file != null) {
      //      String directory = dialog.getDirectory();
      //      String filename = dialog.getFile();

      File inputFile = file.toFile(); // new File(directory, filename);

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

    // right now this is the only way to update the screen, it is not happening on an
    // interval.
    // but rather every time the input changes, it works for now at least.

    // the reason it is not happening on an interval is because raylib does not support nested
    // rendering to textures so the rendering needs to be handled outside of the canvas:s draw()
    // function. In the future this will probably be fixed by introducing a stack based api for
    // texture handling and so this is just a temporary solution.
  }

  @Override
  public void executeAction(Input input) {
    switch (input.type()) {
      case normal -> {
        cursorOverCanvas = true;
        handleKeyboardInput(input);

        // Presses, drags and releases are delivered separately to captured targets.
        if (!hasMouseButtonInput(input)) {
          canvas.getWorkspace().handleToolInput(input);
        }
        updateCursor(input);

        if (input.scroll() != 0) {
          modifyZoom(input.scroll());
        }
      }
      case hold -> {
        canvas.getWorkspace().handleToolInput(input);
        updateCursor(input);
      }
      case previous -> {
        // A subsequent normal event will restore the cursor if this canvas is still hovered.
        cursorOverCanvas = false;
        resetCursor();
      }
    }
  }

  private boolean hasMouseButtonInput(Input input) {
    return isActive(input.mouseLeft())
        || isActive(input.mouseRight())
        || isActive(input.mouseMiddle());
  }

  private boolean isActive(Button button) {
    return button.down() || button.hold() || button.released();
  }

  private void updateCursor(Input input) {
    if (canvas.getWorkspace().getActiveTool() instanceof StrokeTool strokeTool) {
      if (cursorOverCanvas) {
        strokeTool.setCursorPosition(input.xPos(), input.yPos());
      } else {
        resetCursor();
      }
    }
  }

  private void resetCursor() {
    if (canvas.getWorkspace().getActiveTool() instanceof StrokeTool strokeTool) {
      strokeTool.setCursorPosition(canvas.getWidth() / 2, canvas.getHeight() / 2);
    }
  }

  private Button key(Input input, int keyCode) {
    return input.keys().getOrDefault(keyCode, INACTIVE);
  }

  private void handleKeyboardInput(Input input) {
    Workspace workspace = canvas.getWorkspace();
    boolean control = key(input, KEY_LEFT_CONTROL).hold();

    panWithSpace(key(input, KEY_SPACE));

    if (!isSpaceDown) {
      if (control && key(input, KEY_S).down()) {
        saveFile();
      } else if (control && key(input, KEY_L).down()) {
        try {
          WorkspaceData data = WorkspaceFile.loadWorkspace();

          if (data == null) throw new IOException("no data loaded");

          canvas.setWorkspaceData(data);
        } catch (IOException e) {
          e.printStackTrace();
        }
      } else if (key(input, KEY_B).down()) {
        workspace.selectTool(ToolID.BRUSH);
      } else if (key(input, KEY_E).down()) {
        workspace.selectTool(ToolID.ERASER);
      } else if (key(input, KEY_H).down()) {
        workspace.selectTool(ToolID.PAN);
      } else if (key(input, KEY_G).down()) {
        workspace.selectTool(ToolID.PAINT_BUCKET);
      } else if (key(input, KEY_L).down()) {
        workspace.selectTool(ToolID.LINE);
      } else if (key(input, KEY_V).down()) {
        workspace.selectTool(ToolID.MOVE);
      } else if (key(input, KEY_R).down()) {
        canvas.resetView();
      } else if (key(input, KEY_U).down()) {
        addImage();
      } else if (key(input, KEY_O).down()) {
        try {
          WorkspaceFile.saveWorkspace(workspace.getData());
        } catch (IOException e) {
          e.printStackTrace();
        }
      }
    }

    // Loading a workspace can replace the original instance.
    workspace = canvas.getWorkspace();

    Tool activeTool = workspace.getActiveTool();
    ToolSettings settings = activeTool.getSettings();
    float modifier = input.frameTime();

    if (!control) {
      if (key(input, KEY_W).hold()) {
        settings.updateSettingIfExists(CommonStrokeSettings.SIZE, size -> size + 40f * modifier);
      } else if (key(input, KEY_S).hold()) {
        settings.updateSettingIfExists(CommonStrokeSettings.SIZE, size -> size - 40f * modifier);
      }

      if (key(input, KEY_D).hold()) {
        settings.updateSettingIfExists(
            CommonStrokeSettings.OPACITY, opacity -> opacity + 0.75f * modifier);
      } else if (key(input, KEY_A).hold()) {
        settings.updateSettingIfExists(
            CommonStrokeSettings.OPACITY, opacity -> opacity - 0.75f * modifier);
      }
    }

    if (control && key(input, KEY_Z).down()) {
      workspace.undo();
    }

    if (control && key(input, KEY_Y).down()) {
      workspace.redo();
    }
  }

  private void panWithSpace(Button space) {
    if (!isSpaceDown && space.hold()) {
      isSpaceDown = true;
      toolBeforePan = canvas.getWorkspace().getActiveToolId();
      canvas.getWorkspace().selectTool("pan");
    }

    if (isSpaceDown && !space.hold()) {
      isSpaceDown = false;
      canvas.getWorkspace().selectTool(toolBeforePan);
    }
  }
}
