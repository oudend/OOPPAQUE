package se.chalmers.group7.core.layers;

import se.chalmers.group7.core.canvas.CanvasData;

/**
 * stores data of layers.
 *
 * @param transform transform of the layer.
 * @param settings settings of the layer.
 * @param canvasData data of the internal canvas.
 */
public record LayerData(LayerTransform transform, LayerSettings settings, CanvasData canvasData) {}
