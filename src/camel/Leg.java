package camel;

import java.awt.Color;

public class Leg {
	private int x, y, width, height;
	private boolean hasknee;
	
	
	public Leg(int x, int y, int width, int height, boolean hasknee) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = 150;
		this.hasknee = hasknee;
		
	}
	
	public void draw() {
		Canvas.PEN.setColor(new Color(160, 82, 45));
		Canvas.PEN.fillRect(x, y, width, height);
		Canvas.PEN.setColor(Color.BLACK);
		Canvas.PEN.drawRect(x, y, width, height);
		
		//Knee
		
		if(hasknee) {
			Canvas.PEN.setColor(new Color(139, 69, 19));
			Canvas.PEN.fillRect(x, y, width, height);

		}
		
		//Hoof
		Canvas.PEN.setColor(Color.DARK_GRAY);
		Canvas.PEN.fillRect(x, y + height - 15, width, 15);
		
		
	}
	
	
	
	

}
