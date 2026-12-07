package se.chalmers.group7.core.elements.CanvasBlock.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import se.chalmers.group7.core.workspace.WorkspaceData;
import se.chalmers.group7.core.workspace.WorkspaceSerializer;
import se.chalmers.group7.utils.NativeFileDialogs;

/** most likely temporary utility file for saving and loading workspace data. */
public class WorkspaceFile {

  private static final String EXTENSION = "oopaque";

  public static void saveWorkspace(WorkspaceData data) throws IOException {
    Path file = NativeFileDialogs.showDialog(NativeFileDialogs.DialogType.SAVE, List.of(EXTENSION));

    if (file == null) {
      return;
    }

    byte[] bytes = WorkspaceSerializer.serialize(data);
    Files.write(file, bytes);
  }

  public static WorkspaceData loadWorkspace() throws IOException {
    Path file = NativeFileDialogs.showDialog(NativeFileDialogs.DialogType.OPEN, List.of(EXTENSION));

    if (file == null) {
      return null;
    }

    byte[] bytes = Files.readAllBytes(file);

    return WorkspaceSerializer.deserialize(bytes);
  }
}
