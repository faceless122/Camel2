package camel;

public class Camel {
    
    private Body body;
    private Hump hump1;
    private Hump hump2;
    private Neck neck;
    private Head head;
    private Snout snout;
    private Eye eye;
    private Ear ear;
    private Leg frontLeftLeg;
    private Leg frontRightLeg;
    private Leg backLeftLeg;
    private Leg backRightLeg;
    private Tail tail;
    
    public Camel(int x, int y, int width, int height) {
        // Body
        body = new Body(x, y, width, height);
        
        // Humps
        hump1 = new Hump(x + width/4, y - height/4, width/4, height/2);
        hump2 = new Hump(x + width/2, y - height/5, width/4, height/2);
        
        // Neck
        neck = new Neck(x + width*3/4, y - height/2, width/6, height/1);
        
        // Head
        head = new Head(x + width*4/5, y - height*2/3, width/4, height/3);
        
        // Snout
        snout = new Snout(x + width*9/10, y - height*2/3 + height/9, width/5, height/5);
        
        // Eye
        eye = new Eye(x + width*4/5 + 15, y - height*2/3 + 15, 10, 12);
        
        // Ear
        ear = new Ear(x + width*4/5 + 5, y - height*2/3 - 5, 20, 15);
        
        // Legs
        frontLeftLeg = new Leg(x + width/6, y + height - height/4, width/8, height/2, true);
        frontRightLeg = new Leg(x + width/3, y + height - height/4, width/8, height/2, false);
        backLeftLeg = new Leg(x + width*2/3, y + height - height/4, width/8, height/2, true);
        backRightLeg = new Leg(x + width*5/6, y + height - height/4, width/8, height/2, false);
        
        // Tail
        tail = new Tail(x + width/300, y + height/2, width/16, height/6);
    }
    
    public void draw() {
        // Draw back legs first (behind body)
        backLeftLeg.draw();
        backRightLeg.draw();
        
        // Draw tail
        tail.draw();
        
        // Draw body
        body.draw();
        
        // Draw humps
        hump1.draw();
        hump2.draw();
        
        // Draw front legs (in front of body)
        frontLeftLeg.draw();
        frontRightLeg.draw();
        
        // Draw neck
        neck.draw();
        
        // Draw head
        head.draw();
        
        // Draw snout
        snout.draw();
        
        // Draw ear
        ear.draw();
        
        // Draw eye
        eye.draw();
    }
}