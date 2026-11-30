package se.chalmers.group7.core.workspace;

import java.util.List;
import se.chalmers.group7.core.layers.LayerData;
import se.chalmers.group7.core.rendering.CameraData;

public record WorkspaceData(
    int width,
    int height,
    List<LayerData> layerData,
    int activeLayerIndex,
    CameraData cameraData) {}
