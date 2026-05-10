package camel;

import java.awt.Color;

public class Tail {
	private int x, y, width, height;
	
	
	public Tail(int x, int y, int width, int height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = 150;
	}
	
	public void draw() {
		Canvas.PEN.setColor(new Color(160, 82, 45));
		Canvas.PEN.fillOval(x, y, width, height);
		
		
		//Tail tuft
		Canvas.PEN.setColor(Color.DARK_GRAY);
		Canvas.PEN.drawRect(x - width/3, y + height/3, width/2, height/2);
	}

}
