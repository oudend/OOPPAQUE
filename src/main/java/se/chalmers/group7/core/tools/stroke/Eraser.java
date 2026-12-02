package se.chalmers.group7.core.tools.stroke;

import static com.raylib.Colors.WHITE;

import se.chalmers.group7.core.canvas.BlendingMode;
import se.chalmers.group7.core.layers.LayerManager;
import se.chalmers.group7.core.operations.OperationManager;
import se.chalmers.group7.core.rendering.Camera;

/**
 * tool for erasing from a layer.
 *
 * @see se.chalmers.group7.core.layers.Layer
 */
public class Eraser extends StrokeTool {

  public Eraser(OperationManager operationManager, LayerManager layerManager, Camera camera) {
    super(operationManager, layerManager, camera, WHITE);
  }

  @Override
  protected BlendingMode getBlendingMode() {
    return BlendingMode.LINEAR_SUBTRACTIVE_ERASE;
  }
}
