package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import com.raylib.Raylib.Texture;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import se.chalmers.group7.core.canvas.RaylibCanvas;
import se.chalmers.group7.core.elements.CanvasBlock.utils.WorkspaceFile;
import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.layers.PixelLayer;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.Tool;
import se.chalmers.group7.core.tools.ToolID;
import se.chalmers.group7.core.tools.settings.ToolSettings;
import se.chalmers.group7.core.tools.stroke.CommonStrokeSettings;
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
  private final CanvasBlock canvas;

  // for using pan tool by holding space
  private boolean isSpaceDown = false;
  private String toolBeforePan = "brush"; // default is brush
  private String selectedTool = "brush";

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
    Workspace workspace = canvas.getWorkspace();

    panWithSpace();

    if (!isSpaceDown) {
      if (IsKeyPressed(KEY_B)) {
        workspace.selectTool(ToolID.BRUSH);
      } else if (IsKeyPressed(KEY_E)) {
        workspace.selectTool(ToolID.ERASER);
      } else if (IsKeyPressed(KEY_H)) {
        workspace.selectTool(ToolID.PAN);
      } else if (IsKeyPressed(KEY_G)) {
        workspace.selectTool(ToolID.PAINT_BUCKET);
      } else if (IsKeyPressed(KEY_V)) {
        workspace.selectTool(ToolID.MOVE);
      } else if (IsKeyPressed(KEY_R)) {
        canvas.resetView();
      } else if (IsKeyDown(KEY_LEFT_CONTROL) && IsKeyPressed(KEY_S)) {
        saveFile();
      } else if (IsKeyPressed(KEY_U)) {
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

          if (data == null) throw new IOException("no data loaded");

          // probably this should be handled by some object that is above both canvas and
          // ACanvasInput
          // for instance App but App is very WIP anyways.
          canvas.setWorkspaceData(data);
        } catch (IOException e) {
          e.printStackTrace();
          //        throw new RuntimeException(e);
        }
      }
    }

    Tool activeTool = workspace.getActiveTool();

    float modifier = GetFrameTime();

    Optional<ToolSettings> Osettings = activeTool.getSettings();

    if (Osettings.isPresent()) {

      ToolSettings settings = Osettings.get();

      if (IsKeyDown(KEY_W)) {
        settings.updateSettingIfExists(CommonStrokeSettings.SIZE, size -> size + 40f * modifier);
      } else if (IsKeyDown(KEY_S)) {
        settings.updateSettingIfExists(CommonStrokeSettings.SIZE, size -> size - 40f * modifier);
      }

      if (IsKeyDown(KEY_D)) {
        settings.updateSettingIfExists(
            CommonStrokeSettings.OPACITY, opacity -> opacity + 0.75f * modifier);
      } else if (IsKeyDown(KEY_A)) {
        settings.updateSettingIfExists(
            CommonStrokeSettings.OPACITY, opacity -> opacity - 0.75f * modifier);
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
    canvas.getWorkspace().selectTool(name);
  }

  private void panWithSpace() {
    if (!isSpaceDown && IsKeyPressed(KEY_SPACE)) {
      isSpaceDown = true;
      toolBeforePan = selectedTool;
      canvas.getWorkspace().selectTool("pan");
    }

    if (isSpaceDown && IsKeyReleased(KEY_SPACE)) {
      isSpaceDown = false;
      canvas.getWorkspace().selectTool(toolBeforePan);
    }
  }
}
