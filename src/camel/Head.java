package camel;

import java.awt.Color;

public class Head {
	private int x, y,  width,  height;
	
	
	public Head(int x, int y, int width, int height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
	
	}
	
	public void draw() {
		Canvas.PEN.setColor(new Color(160, 82, 45));
		Canvas.PEN.fillOval(x, y, width, height);
		Canvas.PEN.setColor(Color.BLACK);
		Canvas.PEN.drawOval(x, y, width, height);
	}

}
