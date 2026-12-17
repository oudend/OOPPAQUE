package se.chalmers.group7.viewport.rendering;

import com.raylib.Raylib;
import se.chalmers.group7.viewport.canvas.BlendingMode;

public record LayerPreview(Raylib.Texture texture, BlendingMode blending) {}
