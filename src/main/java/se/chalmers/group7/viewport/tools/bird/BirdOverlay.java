package se.chalmers.group7.viewport.tools.bird;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.rendering.overlays.ScreenOverlay;

public class BirdOverlay implements ScreenOverlay {

  private final Model model;
  private final Model birdModel;
  private final Vector3 birdPos;
  private final Camera3D camera;

  public BirdOverlay(Model model, Camera3D camera, Model birdModel, Vector3 birdPos) {
    this.model = model;
    this.camera = camera;

    this.birdModel = birdModel;
    this.birdPos = birdPos;
  }

  @Override
  public void render(Camera screenCamera, int width, int height) {
    BeginMode3D(camera);

    Raylib.DrawModel(birdModel, birdPos, 1.0f, WHITE);
    DrawModel(model, new Vector3().x(0).y(0).z(0), 1.0f, WHITE);

    EndMode3D();
  }
}
