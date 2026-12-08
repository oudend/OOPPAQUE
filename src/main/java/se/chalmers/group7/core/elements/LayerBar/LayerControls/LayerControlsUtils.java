package se.chalmers.group7.core.elements.LayerBar.LayerControls;

import se.chalmers.group7.core.workspace.Workspace;

class LayerControlsUtils {
  public static void swapUp(Workspace workspace) {
    if (workspace.getActiveLayer().isEmpty()) return;
    int index = workspace.getActiveLayerIndex();

    if (index >= workspace.getLayers().size() - 1) return;
    workspace.swapLayers(index, index + 1);
    workspace.selectLayer(index + 1);
  }

  public static void swapDown(Workspace workspace) {
    if (workspace.getActiveLayer().isEmpty()) return;
    int index = workspace.getActiveLayerIndex();

    if (index <= 0) return;
    workspace.swapLayers(index, index - 1);
    workspace.selectLayer(index - 1);
  }
}
