package se.chalmers.group7.core.elements.CanvasBlock.utils;

import java.awt.FileDialog;
import java.awt.Frame;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import se.chalmers.group7.core.workspace.WorkspaceData;
import se.chalmers.group7.core.workspace.WorkspaceSerializer;

/** most likely temporary utility file for saving and loading workspace data. */
public class WorkspaceFile {

  private static final String EXTENSION = ".oopaque";

  public static void saveWorkspace(WorkspaceData data) throws IOException {
    FileDialog dialog = new FileDialog((Frame) null, "Save Workspace", FileDialog.SAVE);

    dialog.setFile("workspace" + EXTENSION);

    dialog.setFilenameFilter((dir, name) -> name.toLowerCase().endsWith(EXTENSION));

    dialog.setVisible(true);

    if (dialog.getFile() == null) {
      return;
    }

    String filename = dialog.getFile();

    if (!filename.toLowerCase().endsWith(EXTENSION)) {
      filename += EXTENSION;
    }

    File file = new File(dialog.getDirectory(), filename);

    byte[] bytes = WorkspaceSerializer.serialize(data);

    Files.write(file.toPath(), bytes);
  }

  public static WorkspaceData loadWorkspace() throws IOException {
    FileDialog dialog = new FileDialog((Frame) null, "Open Workspace", FileDialog.LOAD);

    dialog.setFile("*" + EXTENSION);

    dialog.setFilenameFilter((dir, name) -> name.toLowerCase().endsWith(EXTENSION));

    dialog.setVisible(true);

    if (dialog.getFile() == null) {
      return null;
    }

    File file = new File(dialog.getDirectory(), dialog.getFile());

    byte[] bytes = Files.readAllBytes(file.toPath());

    return WorkspaceSerializer.deserialize(bytes);
  }
}
