package se.chalmers.group7.core.tools.stroke;

import com.raylib.Raylib.Color;
import se.chalmers.group7.core.canvas.BlendingMode;
import se.chalmers.group7.core.layers.LayerManager;
import se.chalmers.group7.core.operations.OperationManager;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.ColorAdjustable;
import se.chalmers.group7.core.tools.ColorSetting;

/**
 * tool for drawing to a layer.
 *
 * @see se.chalmers.group7.core.layers.Layer
 */
public class Brush extends StrokeTool implements ColorAdjustable {

  public Brush(
      OperationManager operationManager,
      LayerManager layerManager,
      Camera camera,
      Color drawColor) {
    super(operationManager, layerManager, camera, drawColor);
  }

  public void SetColor(Color newColor) {
    this.color.setColor(newColor);
  }

  public ColorSetting GetColor() {
    return this.color;
  }

  @Override
  protected BlendingMode getBlendingMode() {
    return BlendingMode.NORMAL;
  }
}
