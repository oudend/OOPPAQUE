package se.chalmers.group7.core.workspace;

import java.util.List;
import se.chalmers.group7.core.layers.LayerData;
import se.chalmers.group7.core.rendering.CameraData;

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
