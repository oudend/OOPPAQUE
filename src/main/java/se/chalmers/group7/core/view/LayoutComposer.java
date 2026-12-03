package se.chalmers.group7.core.view;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import java.util.List;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlockRenderer;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasBlock;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasRenderer;
import se.chalmers.group7.core.elements.ImageBlock.ImageBlock;
import se.chalmers.group7.core.elements.ImageBlock.ImageBlockRenderer;
import se.chalmers.group7.core.elements.LayoutLayer.LayerRenderer;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;
import se.chalmers.group7.core.elements.TextBlock.TextBlockRenderer;
import se.chalmers.group7.core.registries.rendering.DrawContext;
import se.chalmers.group7.core.registries.rendering.LayoutRenderRegistry;

public class LayoutComposer {
  private final LayoutRenderRegistry registry;

  public LayoutComposer() {
    registry = new LayoutRenderRegistry("VIEW");
    registerDefaultRenderers();
  }

  public void draw(List<LayoutLayer> layers) {
    BeginDrawing();
    ClearBackground(WHITE);
    for (LayoutLayer l : layers) {
      registry.executeR(l, new DrawContext(0, 0));
    }

    EndDrawing();
  }

  private void registerDefaultRenderers() {
    registry.register(BoxBlock.class, new BoxBlockRenderer());
    registry.register(CanvasBlock.class, new CanvasRenderer());
    registry.register(LayoutLayer.class, new LayerRenderer());
    registry.register(TextBlock.class, new TextBlockRenderer());
    registry.register(ImageBlock.class, new ImageBlockRenderer());
  }
}
