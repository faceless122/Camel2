package camel;

import java.awt.Color;

public class Cactus {
    private int x, y, height;
    
    public Cactus(int x, int y, int height) {
        this.x = x;
        this.y = y;
        this.height = height;
    }
    
    public void draw() {
        // Main trunk
        Canvas.PEN.setColor(new Color(34, 139, 34));
        Canvas.PEN.fillRect(x, y, 15, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x, y, 15, height);
        
        
        // Left arm
        Canvas.PEN.setColor(new Color(34, 139, 34));
        Canvas.PEN.fillRect(x - 12, y + 20, 12, 40);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x - 12, y + 20, 12, 40);
        
        // Right arm
        Canvas.PEN.setColor(new Color(34, 139, 34));
        Canvas.PEN.fillRect(x + 15, y + 30, 12, 35);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x + 15, y + 30, 12, 35);
        
        // Spines
        Canvas.PEN.setColor(new Color(144, 238, 144));
        for (int i = 0; i < height/15; i++) {
            Canvas.PEN.drawLine(x + 15, y + 10 + i*15, x + 22, y + 10 + i*15);
            Canvas.PEN.drawLine(x, y + 10 + i*15, x - 7, y + 10 + i*15);
        }
    }
}