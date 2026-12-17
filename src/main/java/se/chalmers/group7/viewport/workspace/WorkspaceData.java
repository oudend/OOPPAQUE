package se.chalmers.group7.viewport.workspace;

import java.util.List;
import se.chalmers.group7.viewport.camera.CameraData;
import se.chalmers.group7.viewport.layers.LayerData;

/**
 * @param width the width of the workspace.
 * @param height the height of the workspace.
 * @param layerData the layer data of the workspace.
 * @param activeLayerIndex the active layer index of the workspace.
 * @param cameraData the camera data of the workspace.
 * @see LayerData
 * @see CameraData
 */
public record WorkspaceData(
    int width,
    int height,
    List<LayerData> layerData,
    int activeLayerIndex,
    CameraData cameraData) {}
