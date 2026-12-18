package se.chalmers.group7.editor.actionpanel;

import static com.raylib.Raylib.*;
import static com.raylib.Raylib.ExportImage;
import static com.raylib.Raylib.UnloadImage;

import com.raylib.Raylib;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.List;
import se.chalmers.group7.editor.UiValues;
import se.chalmers.group7.editor.files.NativeFileDialogs;
import se.chalmers.group7.editor.files.WorkspaceFile;
import se.chalmers.group7.editor.toolbar.ToolBar;
import se.chalmers.group7.ui.components.Spacer;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxProperties;
import se.chalmers.group7.ui.components.box.Direction;
import se.chalmers.group7.viewport.canvas.RaylibCanvas;
import se.chalmers.group7.viewport.layers.PixelLayer;
import se.chalmers.group7.viewport.workspace.WorkspaceData;
import se.chalmers.group7.viewport.workspace.WorkspaceFactory;
import se.chalmers.group7.viewport.workspace.WorkspaceManager;
import se.chalmers.group7.viewport.workspace.WorkspaceRenderer;

/** An editor-component that creates and holds action related buttons. */
public class ActionPanel extends BoxBlock {
  private static final int BUTTON_WIDTH = 50;
  private static final int BUTTON_COUNT = 6;
  private static final int SPACER_COUNT = 2;
  public static final int WIDTH =
      BUTTON_COUNT * BUTTON_WIDTH
          + 2 * UiValues.PADDING_MEDIUM
          + SPACER_COUNT * UiValues.SPACING_MEDIUM;

  private Raylib.Image loadImage(String name, String extension) {
    try (InputStream input = ToolBar.class.getClassLoader().getResourceAsStream(name + extension)) {

      if (input == null) {
        throw new RuntimeException("Could not find " + name + extension);
      }

      byte[] imageBytes = input.readAllBytes();

      Raylib.Image image = Raylib.LoadImageFromMemory(extension, imageBytes, imageBytes.length);

      Raylib.ImageFlipVertical(image);

      return image;
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  private BoxProperties newButtonProps() {
    return new BoxProperties()
        .setColor(UiValues.BUTTON_COLOR)
        .setBorderColor(UiValues.BORDER_COLOR)
        .setBorderSize(UiValues.DEFAULT_BORDER_SIZE)
        .setPaddingX(UiValues.PADDING_MEDIUM)
        .setPaddingY(UiValues.PADDING_MEDIUM);
  }

  private ActionButton createButton(int buttonSize, Raylib.Image image, Runnable callback) {
    ActionButton button = new ActionButton(newButtonProps(), buttonSize, buttonSize, image);
    button.addAction(new AActionButton(callback));

    return button;
  }

  public ActionPanel(WorkspaceManager workspaceManager, int width, int height) {
    super(
        new BoxProperties()
            .setColor(UiValues.BACKGROUND_COLOR)
            .setDirection(Direction.row)
            .setPaddingX(UiValues.PADDING_MEDIUM)
            .setPaddingY(UiValues.PADDING_MEDIUM),
        WIDTH,
        height);

    int buttonSize = height;

    addChild(
        createButton(
            BUTTON_WIDTH,
            loadImage("undo", ".png"),
            () -> {
              workspaceManager.getWorkspace().undo();
            }));

    addChild(
        createButton(
            BUTTON_WIDTH,
            loadImage("redo", ".png"),
            () -> {
              workspaceManager.getWorkspace().redo();
            }));

    addChild(new Spacer(UiValues.SPACING_MEDIUM, height));

    addChild(
        createButton(
            BUTTON_WIDTH,
            loadImage("load-workspace", ".png"),
            () -> {
              WorkspaceData data = null;
              try {
                data = WorkspaceFile.loadWorkspace();
                if (data != null) {
                  workspaceManager.setWorkspace(WorkspaceFactory.fromData(data));
                }
              } catch (IOException e) {
                throw new RuntimeException(e);
              }
            }));

    addChild(
        createButton(
            BUTTON_WIDTH,
            loadImage("save", ".png"),
            () -> {
              try {
                WorkspaceFile.saveWorkspace(workspaceManager.getWorkspace().getData());
              } catch (IOException e) {
                throw new RuntimeException(e);
              }
            }));

    addChild(new Spacer(UiValues.SPACING_MEDIUM, height));

    addChild(
        createButton(
            BUTTON_WIDTH,
            loadImage("load-image", ".png"),
            () -> {
              Path file =
                  NativeFileDialogs.showDialog(
                      NativeFileDialogs.DialogType.OPEN,
                      "image",
                      List.of(
                          "png", "jpg", "jpeg", "bmp", "gif", "qoi", "tga", "psd", "hdr", "pic"));

              if (file != null) {
                File inputFile = file.toFile(); // new File(directory, filename);
                System.out.println("Loading image: " + inputFile.getAbsolutePath());
                Raylib.Image image = LoadImage(inputFile.getAbsolutePath());

                workspaceManager
                    .getWorkspace()
                    .addLayer(new PixelLayer(RaylibCanvas.fromImage(image)));

                Raylib.UnloadImage(image);
              }
            }));

    addChild(
        createButton(
            BUTTON_WIDTH,
            loadImage("export-image", ".png"),
            () -> {
              // temporary renderer for rendering just the image.
              WorkspaceRenderer renderer =
                  new WorkspaceRenderer(workspaceManager.getWorkspace(), width, height);

              Raylib.Texture render = renderer.getWorkspaceRender();

              Raylib.Image image = LoadImageFromTexture(render);
              ImageFlipVertical(image);

              Path file =
                  NativeFileDialogs.showDialog(
                      NativeFileDialogs.DialogType.SAVE, "image", List.of("png"));

              if (file != null) {
                File outputFile = file.toFile();

                System.out.println("Save to: " + outputFile.getAbsolutePath());

                ExportImage(image, outputFile.getAbsolutePath());
              } else {
                System.out.println("Save cancelled.");
              }

              UnloadImage(image);
            }));
  }
}
