package se.chalmers.group7.viewport.operations;

import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.layers.LayerTransform;

/** operation for transforming a layer. */
public class LayerTransformOperation extends Operation {

  private final Layer layer;

  private final LayerTransform oldTransform;
  private final LayerTransform newTransform;

  /**
   * @param layer layer to transform.
   * @param oldTransform previous transform of the layer.
   * @param newTransform new transform of the layer,
   * @param executed whether the current layer has already been transformed or not.
   */
  public LayerTransformOperation(
      Layer layer, LayerTransform oldTransform, LayerTransform newTransform, boolean executed) {

    super(executed);

    this.layer = layer;
    this.oldTransform = oldTransform;
    this.newTransform = newTransform;
  }

  @Override
  public void redo() {
    super.redo();
    layer.setLayerTransform(newTransform);
  }

  @Override
  public void undo() {
    super.undo();
    layer.setLayerTransform(oldTransform);
  }
}
