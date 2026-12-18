package se.chalmers.group7.editor.files;

import static org.lwjgl.system.MemoryUtil.memUTF8;
import static org.lwjgl.util.nfd.NativeFileDialog.*;

import java.nio.file.Path;
import java.util.List;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.nfd.NFDFilterItem;

/** utility-class for creating os-native file dialogs. */
public final class NativeFileDialogs {

  /**
   * The type of the dialog.
   *
   * <p>OPEN for a file-opening dialog. SAVE for a save-file dialog.
   */
  public enum DialogType {
    OPEN,
    SAVE
  }

  private static boolean initialized = false;

  private NativeFileDialogs() {}

  /** Initializes the underlying library for file dialogs. */
  public static void initialize() {
    if (initialized) {
      return;
    }

    int result = NFD_Init();

    if (result != NFD_OKAY) {
      throw new IllegalStateException("Failed to initialize NFD: " + NFD_GetError());
    }

    initialized = true;
  }

  /** disposes of the underlying library for file dialogs. */
  public static void dispose() {
    if (!initialized) {
      return;
    }

    NFD_Quit();
    initialized = false;
  }

  private static String getExtension(Path path) {
    String fileName = path.getFileName().toString();
    int dotIndex = fileName.lastIndexOf('.');

    if (dotIndex <= 0) {
      return "";
    }

    return fileName.substring(dotIndex + 1);
  }

  private static NFDFilterItem.Buffer computeFilter(MemoryStack stack, List<String> extensions) {
    var filters = org.lwjgl.util.nfd.NFDFilterItem.malloc(extensions.size(), stack);

    for (int i = 0; i < extensions.size(); i++) {
      String extension = extensions.get(i);

      String safeExtension = extension.replaceAll("[^\\p{Alpha}\\d]+", "");

      String capitalizedExtension =
          safeExtension.substring(0, 1).toUpperCase() + safeExtension.substring(1);

      filters.get(i).name(stack.UTF8(capitalizedExtension)).spec(stack.UTF8(safeExtension));
    }

    return filters;
  }

  public static Path showDialog(DialogType type, List<String> extensions) {
    return showDialog(type, extensions.getFirst(), extensions);
  }

  /**
   * opens a native file dialog with the given type and
   *
   * @param type the type of the dialog.
   * @param defaultName the default name of the file to be preselected.
   * @param extensions the allowed extensions.
   * @return the path
   */
  public static Path showDialog(DialogType type, String defaultName, List<String> extensions) {
    if (!initialized) {
      throw new IllegalStateException("NativeFileDialogs has not been initialized");
    }

    try (MemoryStack stack = MemoryStack.stackPush()) {
      var filters = computeFilter(stack, extensions);

      PointerBuffer outPath = stack.mallocPointer(1);

      int result = NFD_CANCEL;

      switch (type) {
        case SAVE:
          result = NFD_SaveDialog(outPath, filters, (String) null, defaultName);
          break;
        case OPEN:
          result = NFD_OpenDialog(outPath, filters, (String) null);
          break;
      }

      if (result == NFD_CANCEL) {
        return null;
      }

      if (result == NFD_ERROR) {
        throw new IllegalStateException("NFD error: " + NFD_GetError());
      }

      long pathAddress = outPath.get(0);

      try {
        Path path = Path.of(memUTF8(pathAddress));

        if (type == DialogType.SAVE) {
          String extension = getExtension(path);

          if (!extensions.contains(extension)) {
            path = Path.of(path + extensions.getFirst());
          }

          return path;
        }

        return path;
      } finally {
        NFD_FreePath(pathAddress);
      }
    }
  }
}
