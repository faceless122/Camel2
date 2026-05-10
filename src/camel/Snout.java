package camel;

import java.awt.Color;

public class Snout {
	private int x, y,  width,  height;
	
	
	public Snout(int x, int y, int width, int height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
	
	}
	
	public void draw() {
		Canvas.PEN.setColor(new Color(181, 101, 29));
		Canvas.PEN.fillOval(x, y, width, height);
		Canvas.PEN.setColor(Color.BLACK);
		Canvas.PEN.drawOval(x, y, width, height);
		
		//Nostrils
		
		Canvas.PEN.fillOval(x, y, width, height);
		Canvas.PEN.fillOval(x + width - 15, y + height/2, 4, 4);
	}

}
