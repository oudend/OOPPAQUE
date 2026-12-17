package se.chalmers.group7.core.rendering;

import java.util.Optional;
import se.chalmers.group7.core.layers.Layer;

/**
 * stores layer/preview pairs for the layer renderer.
 *
 * @param layer
 * @param preview
 * @see LayerRenderer
 */
public record LayerEntry(Layer layer, Optional<LayerPreview> preview) {}
