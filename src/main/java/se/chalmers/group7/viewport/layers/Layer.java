package se.chalmers.group7.viewport.layers;

import se.chalmers.group7.viewport.canvas.Canvas;

/**
 * interface for layers which contain a canvas and have their own transformations independently of
 * canvas dimensions.
 */
public interface Layer {
  Canvas getCanvas();

  int getX();

  void setX(int x);

  int getY();

  void setY(int y);

  int getWidth();

  void setWidth(int width);

  int getHeight();

  void setHeight(int height);

  float getRotation();

  void setRotation(float rotation);

  void setLayerTransform(LayerTransform layerTransform);

  LayerData getData();

  LayerTransform getLayerTransform();

  LayerSettings getLayerSettings();
}
