package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import java.awt.*;
import java.io.File;
import se.chalmers.group7.core.canvas.RaylibCanvas;
import se.chalmers.group7.core.layers.PixelLayer;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.OpacityAdjustable;
import se.chalmers.group7.core.tools.Resizable;
import se.chalmers.group7.core.tools.Tool;
import se.chalmers.group7.core.ui.controller.Input;
import se.chalmers.group7.core.ui.model.Action;
import se.chalmers.group7.core.workspace.Workspace;

public class ACanvasInput implements Action {
  private final CanvasBlock canvas;
  private final Workspace workspace;

  public ACanvasInput(CanvasBlock canvas, Workspace workspace) {
    this.canvas = canvas;
    this.workspace = workspace;
  }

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

      workspace.addLayer(new PixelLayer(RaylibCanvas.fromImage(image)));
    } else {
      System.out.println("Image selection cancelled.");
    }
  }

  public void executeAction(Input input) {
    if (input.keyCodes().contains(KEY_A)) {
      workspace.selectTool("brush");
    } else if (IsKeyPressed(KEY_W)) {
      workspace.selectTool("eraser");
    } else if (IsKeyPressed(KEY_M)) {
      workspace.selectTool("pan");
    } else if (IsKeyPressed(KEY_V)) {
      workspace.selectTool("move");
    } else if (input.keyCodes().contains(KEY_S)) {
      saveFile();
    } else if (input.keyCodes().contains(KEY_L)) {
      addImage();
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

    Camera camera = workspace.getCamera();

    camera.zoomAt(
        (canvas.getWidth()) / 2f,
        (canvas.getHeight()) / 2f,
        Math.clamp(
            camera.getZoom() + GetMouseWheelMove() * 0.1f * camera.getZoom(), 0.2f, 1000.0f));

    canvas
        .render(); // right now this is the only way to update the screen, it is not happening on an
    // interval.
    // but rather every time the input changes, it works for now at least.
  }
}
