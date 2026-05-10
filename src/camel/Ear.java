package camel;

import java.awt.Color;

public class Ear {
    private int x, y, width, height;

    public Ear(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void draw() {
        // Triangle points for ear shape
        int[] xPoints = {x, x + width/2, x + width};
        int[] yPoints = {y + height, y, y + height};

        Canvas.PEN.setColor(new Color(160, 82, 45));
        Canvas.PEN.fillPolygon(xPoints, yPoints, 3);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawPolygon(xPoints, yPoints, 3);
    }
}