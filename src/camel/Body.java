package camel;

import java.awt.Color;

public class Body {
	private int x, y, width, height;
	
	public Body(int x, int y, int width, int height) {
		this.x = x;
		this.y = y;
		this.width = 300;
		this.height = 160;
		
	}
	
	public void draw() {
		Canvas.PEN.setColor(new Color(160, 82, 45));
		Canvas.PEN.fillOval(x, y, width, height);
		Canvas.PEN.setColor(Color.BLACK);
		Canvas.PEN.drawOval(x, y, width, height);
	}

}
