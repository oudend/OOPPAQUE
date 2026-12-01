package se.chalmers.group7.core.layers;

/**
 * stores data of layers.
 *
 * @param transform transform of the layer.
 * @param textureBytes texture of the layer.
 */
public record LayerData(LayerTransform transform, byte[] textureBytes, LayerSettings settings) {}
