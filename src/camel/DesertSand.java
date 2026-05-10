package camel;

import java.awt.Color;

public class DesertSand {
    private int x, y, width, height;
    
    public DesertSand(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    public void draw() {
        // Sand ground
        Canvas.PEN.setColor(new Color(238, 214, 175));
        Canvas.PEN.fillRect(x, y, width, height);
        
        // Sand texture
        Canvas.PEN.setColor(new Color(210, 180, 140));
        for (int i = 0; i < 300; i++) {
            int dotX = x + (int)(Math.random() * width);
            int dotY = y + (int)(Math.random() * height);
            Canvas.PEN.fillOval(dotX, dotY, 2, 2);
        }
    }
}
