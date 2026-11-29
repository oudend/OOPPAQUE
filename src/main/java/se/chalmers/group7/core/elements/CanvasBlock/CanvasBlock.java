package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import java.awt.FileDialog;
import java.awt.Frame;
import java.io.File;
import java.util.ArrayList;
import se.chalmers.group7.core.layers.PixelLayer;
import se.chalmers.group7.core.tools.*;
import se.chalmers.group7.core.ui.controller.Input;
import se.chalmers.group7.core.ui.model.LayoutBlock;
import se.chalmers.group7.core.workspace.Workspace;
import se.chalmers.group7.core.workspace.WorkspaceFactory;
import se.chalmers.group7.core.workspace.WorkspaceRenderer;

public class CanvasBlock extends LayoutBlock {
  private Texture texture;

  private final Workspace workspace;
  private final WorkspaceRenderer renderer;

  public CanvasBlock(int width, int height) {
    this.actions = new ArrayList<>();

    workspace = WorkspaceFactory.create(width, height);
    renderer = new WorkspaceRenderer(workspace);

    this.width = width;
    this.height = height;

    workspace.addLayer(new PixelLayer(this.width, this.height));
  }

  public Tool getActiveTool() {
    return workspace.getActiveTool();
  }

  public void onInput(Input input) {
    if (IsKeyDown(KEY_A)) {
      workspace.selectTool("brush");
    } else if (IsKeyDown(KEY_W)) {
      workspace.selectTool("eraser");
    } else if (IsKeyDown(KEY_M)) {
      workspace.selectTool("pan");
    } else if (IsKeyDown(KEY_V)) {
      workspace.selectTool("move");
    } else if (IsKeyDown(KEY_S)) {
      Texture render = renderer.getWorkspaceRender();

      Image image = LoadImageFromTexture(render);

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
  }

  public void draw(int xPos, int yPos) {
    if (texture == null) return;

    Raylib.Rectangle srcRect =
        new Raylib.Rectangle().x(0.0f).y(0.0f).width((float) width).height((float) -height);

    DrawTextureRec(texture, srcRect, new Vector2().x(xPos).y(yPos), WHITE);

    workspace
        .getCamera()
        .zoomAt(
            width / 2f,
            height / 2f,
            Math.clamp(
                workspace.getCamera().getZoom()
                    + GetMouseWheelMove() * 0.1f * workspace.getCamera().getZoom(),
                0.2f,
                1000.0f));
  }

  public void prepareComposite() {
    renderer.render();
    this.texture = renderer.getTexture();
  }
}
