package camel;

import java.awt.Color;

public class Neck {
	private int x, y, width, height;
	
	
	public Neck(int x, int y, int width, int height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
	}
	
	public void draw() {
		Canvas.PEN.setColor(new Color(160, 82, 45));
		Canvas.PEN.fillRect(x, y, width, height);
		Canvas.PEN.setColor(Color.BLACK);
		Canvas.PEN.drawRect(x, y, width, height);
	}

}
