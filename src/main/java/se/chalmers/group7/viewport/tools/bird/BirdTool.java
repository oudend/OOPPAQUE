package se.chalmers.group7.viewport.tools.bird;

import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Optional;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.PointerPointer;
import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.common.input.InputType;
import se.chalmers.group7.editor.toolbar.ToolBar;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.canvas.BlendingMode;
import se.chalmers.group7.viewport.canvas.Canvas;
import se.chalmers.group7.viewport.canvas.RaylibCanvas;
import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.layers.LayerManager;
import se.chalmers.group7.viewport.operations.CanvasDrawOperation;
import se.chalmers.group7.viewport.operations.Operation;
import se.chalmers.group7.viewport.operations.OperationManager;
import se.chalmers.group7.viewport.rendering.overlays.ScreenOverlay;
import se.chalmers.group7.viewport.tools.Tool;
import se.chalmers.group7.viewport.tools.settings.ToolSettings;

public class BirdTool implements Tool {
  private final ToolSettings settings = new ToolSettings(Collections.emptyList());

  private final Raylib.Transform pose0;
  private final PointerPointer<Raylib.Transform> poses;
  private final Raylib.ModelAnimation customAnim;
  private final int targetBoneIndex;
  private final float restX, restY, restZ;
  private final Raylib.Model model;
  private final Raylib.Camera3D camera;

  private final BirdOverlay screenOverlay;

  private String getResourceAbsolutePath(String path) {
    URL URLPath = BirdTool.class.getClassLoader().getResource(path);

    assert URLPath != null;

    try {
      return Paths.get(URLPath.toURI()).toAbsolutePath().toString();
    } catch (URISyntaxException e) {
      throw new RuntimeException(e);
    }
  }

  private Raylib.Model birdModel;
  private Raylib.ModelAnimation birdAnims;
  private Raylib.ModelAnimation birdAnim;
  private IntPointer birdAnimCount = new IntPointer(1);
  private float birdAnimFrame = 0.0f;

  private Raylib.Vector3 birdPos = new Raylib.Vector3();
  private float birdVelX, birdVelY, birdVelZ;
  private boolean isLaunched = false;
  private float launchTimer = 0.0f;

  private final OperationManager operationManager;
  private final LayerManager layerManager;
  private final Camera viewportCamera;

  private final Raylib.Texture splatterTexture;

  private Canvas splatCanvas = new RaylibCanvas(1920, 1080);

  private Raylib.Image loadImage(String name, String extension) {
    try (InputStream input = ToolBar.class.getClassLoader().getResourceAsStream(name + extension)) {

      if (input == null) {
        throw new RuntimeException("Could not find " + name + extension);
      }

      byte[] imageBytes = input.readAllBytes();

      Raylib.Image image = Raylib.LoadImageFromMemory(extension, imageBytes, imageBytes.length);

      Raylib.ImageFlipVertical(image);

      return image;
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  public BirdTool(
      OperationManager operationManager, LayerManager layerManager, Camera viewportCamera) {
    this.operationManager = operationManager;
    this.layerManager = layerManager;
    this.viewportCamera = viewportCamera;

    Raylib.Image image = loadImage("tools/bird/splatter", ".png");
    splatterTexture = LoadTextureFromImage(image);

    camera =
        new Raylib.Camera3D()
            ._position(new Raylib.Vector3().x(0).y(2).z(5))
            .target(new Raylib.Vector3().x(0).y(1).z(0))
            .up(new Raylib.Vector3().x(0).y(1).z(0))
            .fovy(45.0f)
            .projection(CAMERA_PERSPECTIVE);

    birdModel = Raylib.LoadModel(getResourceAbsolutePath("tools/bird/red.glb"));
    // Optional: scale/rotate birdModel once if it's too big or facing the wrong way:
    birdModel.transform(
        Raylib.MatrixMultiply(birdModel.transform(), Raylib.MatrixRotateY((float) Math.PI)));
    birdModel.transform(
        Raylib.MatrixMultiply(birdModel.transform(), Raylib.MatrixScale(0.25f, 0.25f, 0.25f)));
    birdModel.transform(
        Raylib.MatrixMultiply(birdModel.transform(), Raylib.MatrixTranslate(0f, -.25f, -0.2f)));

    birdAnims =
        Raylib.LoadModelAnimations(getResourceAbsolutePath("tools/bird/red.glb"), birdAnimCount);
    if (birdAnimCount.get(0) > 0) {
      birdAnim = new Raylib.ModelAnimation(birdAnims).position(0);
    }

    model = Raylib.LoadModel(getResourceAbsolutePath("tools/bird/slingshot.glb"));
    Raylib.Transform bindPose = model.skeleton().bindPose();

    model.transform(
        Raylib.MatrixMultiply(model.transform(), Raylib.MatrixRotateY((float) Math.PI)));
    model.transform(Raylib.MatrixMultiply(model.transform(), Raylib.MatrixScale(0.5f, 0.5f, 0.5f)));
    model.transform(Raylib.MatrixMultiply(model.transform(), Raylib.MatrixTranslate(0f, -.5f, 0f)));

    screenOverlay = new BirdOverlay(model, camera, birdModel, birdPos);

    targetBoneIndex = getBoneIndex(model, "Bone.Bottom.001");

    int boneCount = model.skeleton().boneCount();
    pose0 = new Raylib.Transform(boneCount);
    for (int i = 0; i < boneCount; i++) {
      Raylib.Transform src = new Raylib.Transform(bindPose).position(i);
      Raylib.Transform dst = new Raylib.Transform(pose0).position(i);
      dst.translation().x(src.translation().x()).y(src.translation().y()).z(src.translation().z());
      dst.rotation()
          .x(src.rotation().x())
          .y(src.rotation().y())
          .z(src.rotation().z())
          .w(src.rotation().w());
      dst.scale().x(src.scale().x()).y(src.scale().y()).z(src.scale().z());
    }

    poses = new PointerPointer<>(1);
    poses.put(0, pose0);

    customAnim = new Raylib.ModelAnimation();
    customAnim.boneCount(boneCount);
    customAnim.keyframeCount(1);
    customAnim.keyframePoses(poses);

    Raylib.Transform targetBone = new Raylib.Transform(pose0).position(targetBoneIndex);
    restX = targetBone.translation().x();
    restY = targetBone.translation().y();
    restZ = targetBone.translation().z();

    // Test moving it by 1.0f (note: +10f might shoot the stretched vertices off-screen!)
    targetBone.translation().x(restX);
    targetBone.translation().y(restY);
    targetBone.translation().z(restZ - 1f);

    // THIS is what actually applies pose0 to the mesh:
    Raylib.UpdateModelAnimation(model, customAnim, 0.0f);
  }

  private int getBoneIndex(Raylib.Model model, String name) {
    int targetBoneIndex = -1;
    int boneCount = model.skeleton().boneCount(); // Jaylib 5.5: model.boneCount()
    Raylib.BoneInfo bones = model.skeleton().bones(); // Jaylib 5.5: model.bones()

    for (int i = 0; i < boneCount; i++) {
      String boneName = bones.position(i).name().getString();
      if (boneName.equals(name)) {
        targetBoneIndex = i;
        break;
      }
    }

    return targetBoneIndex;
  }

  private boolean isGrabbed = false;
  private boolean wasMouseDown = false;
  private float currentX, currentY, currentZ;
  private float velX, velY, velZ;

  private float viewportOffsetX = 0.0f;
  private float viewportOffsetY = 0.0f;

  @Override
  public void onInput(Input input) {
    int x = input.globalX() + 80; // Or Raylib.GetMouseX() if globalX has a window offset
    int y = input.globalY() - 40; // Or Raylib.GetMouseY()

    if (input.type() == InputType.previous) return;
    viewportOffsetX = input.globalX() - input.xPos();
    viewportOffsetY = input.globalY() - input.yPos();

    boolean mouseHeld = input.mouseLeft().hold();
    boolean justPressed = mouseHeld && !wasMouseDown;
    wasMouseDown = mouseHeld;

    // 1. Find the resting bone's World and Screen position
    Raylib.Vector3 restLocal = new Raylib.Vector3().x(restX).y(restY).z(restZ);
    Raylib.Vector3 restWorld = Raylib.Vector3Transform(restLocal, model.transform());
    Raylib.Vector2 restScreen = Raylib.GetWorldToScreen(restWorld, camera);

    float dx = x - restScreen.x();
    float dy = y - restScreen.y();
    float distPx = (float) Math.hypot(dx, dy);

    // 2. Only allow grabbing if the initial click is within 60px of the center
    if (justPressed && distPx <= 60.0f) {
      isGrabbed = true;
      velX = velY = velZ = 0.0f;
    }

    // 3. Release when mouse button is let go
    if (!mouseHeld) {
      if (isGrabbed) {
        isGrabbed = false;

        if (isLaunched) return;

        // Calculate world pull vector: (restWorld - currentBoneWorld)
        Raylib.Vector3 currentLocal = new Raylib.Vector3().x(currentX).y(currentY).z(currentZ);
        Raylib.Vector3 currentWorld = Raylib.Vector3Transform(currentLocal, model.transform());

        float pullX = restWorld.x() - currentWorld.x();
        float pullY = restWorld.y() - currentWorld.y();
        float pullZ = restWorld.z() - currentWorld.z();

        // Only launch if the player pulled back noticeably
        if (pullX * pullX + pullY * pullY + pullZ * pullZ > 0.01f) {
          float launchPower = 12.0f; // Adjust throw strength
          birdVelX = pullX * launchPower;
          birdVelY = pullY * launchPower;
          birdVelZ = pullZ * launchPower;

          // Optional: guarantee it flies forward (-Z) into the scene even on shallow pulls
          if (birdVelZ > -4.0f) {
            birdVelZ = -4.0f;
          }

          isLaunched = true;
          launchTimer = 0.0f;
        }
      }
      return;
    }

    // Don't let the player grab a new shot while the bird is still mid-flight
    if (justPressed && !isLaunched && distPx <= 60.0f) {
      isGrabbed = true;
      velX = velY = velZ = 0.0f;
    }

    // 3. Release when mouse button is let go (update() will animate it back)

    if (!isGrabbed) {
      return;
    }

    // 4. Clamp drag to a max radius (e.g. 200px) instead of cancelling mid-aim
    float maxDragPx = 200.0f;
    float clampedX = x;
    float clampedY = y;
    if (distPx > maxDragPx) {
      float scale = maxDragPx / distPx;
      clampedX = restScreen.x() + dx * scale;
      clampedY = restScreen.y() + dy * scale;
    }

    // 5. Raycast clamped screen point onto Z = restWorld.z()
    Raylib.Ray ray =
        Raylib.GetScreenToWorldRay(new Raylib.Vector2().x(clampedX).y(clampedY), camera);
    float dirZ = ray.direction().z();
    if (Math.abs(dirZ) < 1e-5f) return;

    float t = (restWorld.z() - ray._position().z()) / dirZ;
    if (t <= 0.0f) return;

    Raylib.Vector3 desiredWorld =
        new Raylib.Vector3()
            .x(ray._position().x() + ray.direction().x() * t)
            .y(ray._position().y() + ray.direction().y() * t)
            .z(restWorld.z());

    Raylib.Matrix invModelTransform = Raylib.MatrixInvert(model.transform());
    Raylib.Vector3 desiredLocal = Raylib.Vector3Transform(desiredWorld, invModelTransform);

    // 6. Pull depth along Z based on distance from center
    float pullPx = (float) Math.hypot(clampedX - restScreen.x(), clampedY - restScreen.y());
    float pullFactor = Math.min(1.0f, pullPx / maxDragPx);
    float extraZ = pullFactor * -2.0f;

    currentX = desiredLocal.x();
    currentY = desiredLocal.y();
    currentZ = restZ + extraZ;

    applyBonePose();
  }

  private void paintCircleAtBird() {
    Optional<Layer> activeLayer = layerManager.getActiveLayer();
    Optional<Canvas> activeCanvas = layerManager.getActiveCanvas();
    if (activeLayer.isEmpty() || activeCanvas.isEmpty()) {
      return;
    }

    // 1. Project 3D bird landing position to 2D screen coordinates
    Raylib.Vector2 birdScreen = Raylib.GetWorldToScreen(birdPos, camera);

    // Note: If viewportCamera.screenToLayerCoordinates expects viewport-local coords
    // (like StrokeTool's input.xPos()/yPos()) while GetWorldToScreen gives full-window
    // coords, subtract your viewport's top-left offset (e.g. viewportOffsetX/Y) here:
    float screenX = birdScreen.x() - viewportOffsetX - 40f;
    float screenY = birdScreen.y() - viewportOffsetY + 20f;

    viewportCamera.worldToScreen(birdPos.x(), birdPos.y());

    // 2. Convert screen coordinates -> Layer coordinates
    Raylib.Vector2 layerCoords =
        viewportCamera.screenToLayerCoordinates(activeLayer.get(), screenX, screenY);

    // 3. Draw the circle on a temporary canvas (same as StrokeTool)

    if (splatCanvas.getWidth() != activeLayer.get().getWidth()
        || splatCanvas.getHeight() != activeLayer.get().getHeight()) {
      splatCanvas = new RaylibCanvas(activeLayer.get().getWidth(), activeLayer.get().getHeight());
    }

    float splatRadius = 240.0f / viewportCamera.getZoom(); // Circle radius in canvas pixels
    Raylib.Color splatColor =
        new Raylib.Color().r((byte) 220).g((byte) 40).b((byte) 40).a((byte) 255);

    //        splatCanvas.drawCircle(
    //                layerCoords.x(),
    //                layerCoords.y(),
    //                splatRadius,
    //                splatColor,
    //                BlendingMode.REPLACE
    //        );

    splatCanvas.drawTexture(
        splatterTexture,
        layerCoords.x() - splatRadius * 0.5f,
        layerCoords.y() - splatRadius * 0.5f,
        splatRadius,
        splatRadius,
        BlendingMode.REPLACE);

    // 4. Commit to activeCanvas (use your normal alpha/draw BlendingMode from StrokeTool)
    Operation operation =
        new CanvasDrawOperation(
            activeCanvas.get(),
            BlendingMode
                .NORMAL, // <-- replace with whatever normal draw BlendingMode your enum uses
            splatCanvas.getTexture());
    operationManager.addOperation(operation);
    splatCanvas.clear();
  }

  public void update(float dt) {
    dt = Math.min(dt, 0.05f);

    if (birdAnimCount.get(0) > 0) {
      birdAnimFrame += dt * 60.0f; // Raylib samples glTF animations at ~60 fps
      if (birdAnimFrame >= birdAnim.keyframeCount()) {
        birdAnimFrame %= birdAnim.keyframeCount();
      }
      Raylib.UpdateModelAnimation(birdModel, birdAnim, birdAnimFrame);
    }

    if (isLaunched) {
      birdVelY -= 9.81f * dt;
      birdPos.x(birdPos.x() + birdVelX * dt);
      birdPos.y(birdPos.y() + birdVelY * dt);
      birdPos.z(birdPos.z() + birdVelZ * dt);

      launchTimer += dt;

      // Bird "lands" when it hits the canvas plane (Z <= -6) or drops below floor (Y <= -2)
      boolean hitCanvasWall = birdPos.z() <= -3.0f;
      boolean hitFloor = birdPos.y() <= -2.0f;

      if (hitCanvasWall || hitFloor || launchTimer > 1.0f) {
        if (hitCanvasWall || hitFloor) {
          paintCircleAtBird();
        }
        isLaunched = false;
      }
    } else {
      // Attach bird just in front of the slingshot bone in World Space
      Raylib.Vector3 boneLocal = new Raylib.Vector3().x(currentX).y(currentY).z(currentZ);
      Raylib.Vector3 boneWorld = Raylib.Vector3Transform(boneLocal, model.transform());

      // Adjust these offsets so the bird sits cleanly in front of the pouch
      // (Negative Z = toward the target; Positive Z = toward the camera)
      float forwardOffsetZ = -0.25f;
      float offsetY = 0.0f;

      birdPos.x(boneWorld.x());
      birdPos.y(boneWorld.y() + offsetY);
      birdPos.z(boneWorld.z() + forwardOffsetZ);
    }

    if (!isGrabbed) {
      // Skip math if already settled at rest
      float diffX = restX - currentX;
      float diffY = restY - currentY;
      float diffZ = restZ - currentZ;
      if (diffX * diffX + diffY * diffY + diffZ * diffZ < 1e-6f
          && velX * velX + velY * velY + velZ * velZ < 1e-6f) {
        return;
      }

      // Spring physics back to center
      float stiffness = 360.0f; // Higher = faster snap
      float damping = 14.0f; // Lower = more rubber bounce; 32+ = no bounce

      velX += (diffX * stiffness - velX * damping) * dt;
      velY += (diffY * stiffness - velY * damping) * dt;
      velZ += (diffZ * stiffness - velZ * damping) * dt;

      currentX += velX * dt;
      currentY += velY * dt;
      currentZ += velZ * dt;

      applyBonePose();
    }
  }

  private void applyBonePose() {
    Raylib.Transform targetBone = new Raylib.Transform(pose0).position(targetBoneIndex);
    targetBone.translation().x(currentX).y(currentY).z(currentZ);
    Raylib.UpdateModelAnimation(model, customAnim, 0.0f);
  }

  @Override
  public void onSelected() {}

  @Override
  public void deactivate() {}

  @Override
  public ToolSettings getSettings() {
    return settings;
  }

  @Override
  public Optional<ScreenOverlay> getScreenOverlay() {
    update(GetFrameTime());
    return Optional.of(screenOverlay);
  }
}
