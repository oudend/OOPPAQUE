package se.chalmers.group7.viewport.layers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import se.chalmers.group7.viewport.canvas.Canvas;

/** manages adding/removing layers, active layer, and layer ordering. */
public class LayerManager {
  private final List<Layer> layers = new ArrayList<>();
  private int activeLayerIndex = 0;

  public LayerManager() {}

  public int getActiveLayerIndex() {
    return this.activeLayerIndex;
  }

  public Optional<Layer> getActiveLayer() {

    if (layers.isEmpty()) return Optional.empty();

    return Optional.of(layers.get(this.activeLayerIndex));
  }

  public void setActiveLayer(int activeLayer) {
    this.activeLayerIndex = activeLayer;
  }

  public List<Layer> getLayers() {
    return List.copyOf(layers);
  }

  public static LayerManager fromLayerData(List<LayerData> data) {
    LayerManager layerManager = new LayerManager();

    for (LayerData layerData : data) {
      layerManager.addLayer(PixelLayer.fromData(layerData));
    }

    return layerManager;
  }

  public List<LayerData> getLayerData() {
    return getLayers().stream().map(Layer::getData).toList();
  }

  public void swapLayers(int i, int j) {
    Collections.swap(layers, i, j);
  }

  public Layer getLayer(int index) {
    return layers.get(index);
  }

  public int getLayerCount() {
    return layers.size();
  }

  public int addLayer(Layer layer) {
    layers.add(layer);

    if (activeLayerIndex < 0) activeLayerIndex = 0;

    return layers.size() - 1;
  }

  public void removeLayer(int i) {
    layers.remove(i);

    if (activeLayerIndex >= layers.size()) activeLayerIndex = layers.size() - 1;
  }

  public void removeLayer(Layer layer) {
    layers.remove(layer);

    if (activeLayerIndex >= layers.size()) activeLayerIndex = layers.size() - 1;
  }

  public Optional<Canvas> getActiveCanvas() {
    if (getActiveLayer().isEmpty()) return Optional.empty();
    return Optional.of(getActiveLayer().get().getCanvas());
  }
}
