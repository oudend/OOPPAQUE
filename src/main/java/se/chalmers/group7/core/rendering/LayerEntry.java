package se.chalmers.group7.core.rendering;

import java.util.Optional;
import se.chalmers.group7.core.layers.Layer;

public record LayerEntry(Layer layer, Optional<LayerPreview> preview) {}
