package camel;

public class Application {
    private Camel camel1;
    private Camel camel2;
    private Camel camel3;
    private DesertSand sand;
    private Sun sun;
    private Cloud cloud1;
    private Cloud cloud2;
    private Cloud cloud3;
    private Cactus cactus1;
    private Cactus cactus2;
    private Cactus cactus3;
    
    public Application() {
        // Create camel at center
        camel1 = new Camel(550, 400, 250, 150);
        camel2 = new Camel(1050, 400, 250, 150);
        camel3 = new Camel(1450, 400, 250, 150);
        
        // Desert scenery
        sand = new DesertSand(0, 550, 2500, 500);
        sun = new Sun(100, 80, 60);
        cloud1 = new Cloud(500, 100, 80, 50);
        cloud2 = new Cloud(900, 120, 70, 45);
        cloud3 = new Cloud(1350, 120, 70, 45);
        cactus1 = new Cactus(200, 500, 80);
        cactus2 = new Cactus(850, 510, 70);
        cactus3 = new Cactus(1400, 520, 90);
    }
    
    public void draw() {
        // Draw sky
        Canvas.PEN.setColor(new java.awt.Color(135, 206, 235));
        Canvas.PEN.fillRect(0, 0, 2000, 900);
        
        // Draw sun
        sun.draw();
        
        // Draw clouds
        cloud1.draw();
        cloud2.draw();
        cloud3.draw();
        
        // Draw desert sand
        sand.draw();
        
        // Draw cacti
        cactus1.draw();
        cactus2.draw();
        cactus3.draw();
        
        // Draw camel
        camel1.draw();
        camel2.draw();
        camel3.draw();
    }
}