package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import java.awt.FileDialog;
import java.awt.Frame;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import se.chalmers.group7.core.layers.PixelLayer;
import se.chalmers.group7.core.tools.*;
import se.chalmers.group7.core.ui.controller.Input;
import se.chalmers.group7.core.ui.model.LayoutBlock;
import se.chalmers.group7.core.workspace.*;

public class CanvasBlock extends LayoutBlock {
  private Texture texture;

  private Workspace workspace;
  private WorkspaceRenderer renderer;

  public CanvasBlock(int width, int height) {
    this.actions = new ArrayList<>();

    try {
      WorkspaceData data = WorkspaceFile.loadWorkspace();

      if (data != null) {
        workspace = Workspace.fromData(data);
        renderer = new WorkspaceRenderer(workspace);

        WorkspaceFactory.addTools(workspace);
      } else {
        workspace = WorkspaceFactory.create(width, height);
        renderer = new WorkspaceRenderer(workspace);

        workspace.addLayer(new PixelLayer(this.width, this.height));
      }
    } catch (IOException e) {
      throw new RuntimeException(e);
    }

    this.width = width;
    this.height = height;
  }

  public Tool getActiveTool() {
    return workspace.getActiveTool();
  }

  public void onInput(Input input) {
    if (IsKeyPressed(KEY_A)) {
      workspace.selectTool("brush");
    } else if (IsKeyPressed(KEY_W)) {
      workspace.selectTool("eraser");
    } else if (IsKeyPressed(KEY_M)) {
      workspace.selectTool("pan");
    } else if (IsKeyPressed(KEY_V)) {
      workspace.selectTool("move");
    } else if (IsKeyPressed(KEY_S)) {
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
    } else if (IsKeyPressed(KEY_O)) {
      try {
        WorkspaceFile.saveWorkspace(workspace.getData());
      } catch (IOException e) {
        throw new RuntimeException(e);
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
