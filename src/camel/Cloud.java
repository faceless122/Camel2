package camel;

import java.awt.Color;

public class Cloud {
    private int x, y, width, height;
    
    public Cloud(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    public void draw() {
        Canvas.PEN.setColor(Color.WHITE);
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.fillOval(x + width/3, y - height/3, width, height);
        Canvas.PEN.fillOval(x + width*2/3, y, width, height);
    }
}