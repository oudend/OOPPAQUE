package se.chalmers.group7.core.view;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlockRenderer;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasBlock;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasRenderer;
import se.chalmers.group7.core.elements.LayoutLayer.LayerRenderer;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.registries.rendering.DrawContext;
import se.chalmers.group7.core.registries.rendering.LayoutRenderRegistry;

public class LayoutComposer {
  private final List<LayoutLayer> layers;
  private final LayoutRenderRegistry registry;

  public LayoutComposer() {
    layers = new ArrayList<>();
    registry = new LayoutRenderRegistry("VIEW");
    registerDefualtRenderers();
  }

  public void addLayer(LayoutLayer layer) {
    layers.add(layer);
  }

  public void removeLayer(LayoutLayer layer) {
    layers.remove(layer);
  }

  public void draw() {
    BeginDrawing();
    ClearBackground(WHITE);
    for (LayoutLayer l : layers) {
      registry.executeR(l, new DrawContext(0, 0));
    }

    EndDrawing();
  }

  public void drawWithFPS() {
    BeginDrawing();
    ClearBackground(WHITE);
    for (LayoutLayer l : layers) {
      registry.executeR(l, new DrawContext(0, 0));
    }

    DrawFPS(20, 20);

    EndDrawing();
  }

  private void registerDefualtRenderers() {
    registry.register(BoxBlock.class, new BoxBlockRenderer());
    registry.register(CanvasBlock.class, new CanvasRenderer());
    registry.register(LayoutLayer.class, new LayerRenderer());
  }
}
