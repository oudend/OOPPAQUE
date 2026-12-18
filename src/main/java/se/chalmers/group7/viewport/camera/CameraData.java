package se.chalmers.group7.viewport.camera;

/**
 * The data of the camera (coordinates and zoom). The CameraData is used with memento pattern to
 * make sure the camera can be reconstructed from its data which in turn is used for viewport
 * saving.
 *
 * @param x x position of data.
 * @param y y position of data.
 * @param zoom zoom of camera.
 * @see Camera
 */
public record CameraData(float x, float y, float zoom) {}
