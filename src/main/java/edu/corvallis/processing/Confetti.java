package edu.corvallis.processing;
public class Confetti {
    // Instance variable: every Confetti object gets its own size
    private int size;
    private int speed;
    private int x;
    private int y;
    private int r;
    private int g;
    private int b;
    // TODO: What else does a piece of confetti need to know about itself?
    // Ideas: x, y, speed, color (r, g, b), rotation, drift
    public Confetti(int size, int speed, int x, int y, int r, int g, int b)
    {
        this.size = size;
        this.speed = speed;
        this.x= x;
        this.y = y;
        this.r = r;
        this.g = g;
        this.b = b;
    }


    // Constructor: runs once when a new Confetti object is created
    // No parameters: the piece picks its own random size (3 to 15)
    public Confetti() {
        size = (int)(Math.random()*13+3);
    }

    // Overloaded constructor: the caller chooses the size
    public Confetti(int s) {
        size = s;
    }

    // Getter: lets other classes READ the size
    public int getSize() {
        return size;
    }

    // Setter: lets other classes CHANGE the size
    public void setSize(int s) {
        size = s;
    }
    public void setY(int y)
    {
        this.y =y;
    }
    public int getY()
    {
        return y;
    }
    public int getX()
    {
        return x;
    }
    public void setX(int x)
    {
        this.x = x;
    }
    public void setR(int r)
    {
        this.r = r;
    }
    public int getR()
    {
        return r;
    }
    public int getG()
    {
        return g;
    }
    public int getB()
    {
        return b;
    }
    // TODO: Add a fall() method that moves this piece down the screen
    public void fall()
    {
        this.y += speed;
        System.out.println(speed + " : " + this.y);
        if (y > 600)
        {
            y = -size;
            x = (int) (Math.random() * 800);
        }
    }
} // end Confetti class