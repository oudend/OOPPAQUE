package se.chalmers.group7.core.tools.stroke;

import com.raylib.Raylib.Color;
import se.chalmers.group7.core.canvas.BlendingMode;
import se.chalmers.group7.core.layers.LayerManager;
import se.chalmers.group7.core.operations.OperationManager;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.ColorAdjustable;
import se.chalmers.group7.core.tools.ColorSetting;

public class LineTool extends StrokeTool implements ColorAdjustable {

    public LineTool(
            OperationManager operationManager,
            LayerManager layerManager,
            Camera camera,
            Color drawColor) {
        super(operationManager, layerManager, camera, drawColor);
    }

    /** redraws the whole line, don't update previousX and previousY. */
    @Override
    protected void drawStroke(int x, int y) {
        strokeCanvas.clear();
        drawLine(x, y);
    }

    public void SetColor(Color newColor) {
        this.color.setColor(newColor);
    }

    public ColorSetting GetColor() {
        return this.color;
    }

    @Override
    protected BlendingMode getBlendingMode() {
        return BlendingMode.NORMAL;
    }
}