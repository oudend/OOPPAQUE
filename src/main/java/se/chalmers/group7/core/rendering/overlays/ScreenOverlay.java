package se.chalmers.group7.core.rendering.overlays;

import se.chalmers.group7.core.rendering.Camera;

public interface ScreenOverlay {
  void render(Camera camera, int width, int height);
}
