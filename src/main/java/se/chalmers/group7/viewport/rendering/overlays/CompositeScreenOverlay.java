package se.chalmers.group7.viewport.rendering.overlays;

import java.util.List;
import se.chalmers.group7.viewport.camera.Camera;

/** combines provided screen overlays into one that renders them all sequentially. */
public class CompositeScreenOverlay implements ScreenOverlay {
  List<ScreenOverlay> overlays;

  /**
   * @param overlays overlays to render.
   * @see ScreenOverlay
   */
  public CompositeScreenOverlay(List<ScreenOverlay> overlays) {
    this.overlays = overlays;
  }

  @Override
  public void render(Camera camera, int width, int height) {
    for (ScreenOverlay overlay : overlays) {
      overlay.render(camera, width, height);
    }
  }
}
