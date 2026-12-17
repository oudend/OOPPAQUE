package se.chalmers.group7.viewport.rendering.overlays;

import se.chalmers.group7.viewport.camera.Camera;

/** overlay interface responsible for rendering on top of the screen. */
public interface ScreenOverlay {
  /**
   * renders the overlay to the screen.
   *
   * @param camera camera perspective to render from.
   * @param width width of screen.
   * @param height height of screen.
   */
  void render(Camera camera, int width, int height);
}
