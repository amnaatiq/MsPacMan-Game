// Amna Atiq
// 2/23/26
// Assignment 3 -> Ms. Pacman with Collision Detection

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class MsPacman
{
    // lazy loaded static images
    private static BufferedImage[][] msPacmanImages = null;
    
    // Position and movement
    private double x;
    private double y;
    private double px;  // previous x
    private double py;  // previous y
    private double speed;
    
    // Animation
    private int direction;  // 0=right, 1=left, 2=up, 3=down
    private int frame;      // 0, 1, or 2 (animation frame)
    private int frameCounter;
    
    // Size
    private int w;
    private int h;
    
    // Movement flags
    private boolean movingRight;
    private boolean movingLeft;
    private boolean movingUp;
    private boolean movingDown;
    
    public MsPacman(double x, double y)
    {
        this.x = x;
        this.y = y;
        this.px = x;
        this.py = y;
        this.speed = 3.0;
        this.direction = 0;
        this.frame = 0;
        this.frameCounter = 0;
        this.w = 30;
        this.h = 30;
        this.movingRight = false;
        this.movingLeft = false;
        this.movingUp = false;
        this.movingDown = false;
        
        // Lazy-load images if not already loaded
        if(msPacmanImages == null)
        {
            loadImages();
        }
    }
    
    // Lazy-load all Ms. Pacman images
private static void loadImages()
{
    msPacmanImages = new BufferedImage[4][3];
    
    int[] startImage = {7, 1, 4, 10};  // RIGHT, LEFT, UP, DOWN
    
    try
    {
        for(int dir = 0; dir < 4; dir++)
        {
            for(int frame = 0; frame < 3; frame++)
            {
                int imageNum = startImage[dir] + frame;
                msPacmanImages[dir][frame] = ImageIO.read(new File("images/mspacman" + imageNum + ".png"));
            }
        }
    }
    catch(Exception e)
    {
        e.printStackTrace(System.err);
        System.exit(1);
    }
}
    
    public void update()
    {
        // Update animation frame if moving
        if(movingRight || movingLeft || movingUp || movingDown)
        {
            frameCounter++;
            if(frameCounter >= 5)
            {
                frameCounter = 0;
                frame++;
                if(frame >= 3)
                {
                    frame = 0;
                }
            }
        }
        else
        {
            frame = 0;  // Reset to first frame when not moving
        }
    }
    
    public void draw(Graphics g, int scrollPos)
    {
        if(msPacmanImages != null)
        {
            g.drawImage(msPacmanImages[direction][frame], (int)x, (int)y - scrollPos, w, h, null);
        }
    }
    
    // Set previous position (call at start of game loop)
    public void setPreviousPosition()
    {
        px = x;
        py = y;
    }
    
    // Movement methods
    public void moveRight()
    {
        x += speed;
        direction = 0;
        movingRight = true;
    }
    
    public void moveLeft()
    {
        x -= speed;
        direction = 1;
        movingLeft = true;
    }
    
    public void moveUp()
    {
        y -= speed;
        direction = 2;
        movingUp = true;
    }
    
    public void moveDown()
    {
        y += speed;
        direction = 3;
        movingDown = true;
    }
    
    public void stopMoving()
    {
        movingRight = false;
        movingLeft = false;
        movingUp = false;
        movingDown = false;
    }
    
    // Collision detection
    public boolean collidesWith(Tile tile)
    {
        int myRight = (int)(x + w);
        int myLeft = (int)x;
        int myBottom = (int)(y + h);
        int myTop = (int)y;
        
        int tileRight = tile.getX() + tile.getW();
        int tileLeft = tile.getX();
        int tileBottom = tile.getY() + tile.getH();
        int tileTop = tile.getY();
        
        if(myRight <= tileLeft)
        {
            return false;
        }
        if(myLeft >= tileRight)
        {
            return false;
        }
        if(myBottom <= tileTop)
        {
            return false;
        }
        if(myTop >= tileBottom)
        {
            return false;
        }
        return true;
    }
    
    // Fix collision by snapping to edge of tile
    public void fixCollision(Tile tile)
    {
        // Determine which side Ms. Pacman came from
        int prevRight = (int)(px + w);
        int prevLeft = (int)px;
        int prevBottom = (int)(py + h);
        int prevTop = (int)py;
        
        int tileRight = tile.getX() + tile.getW();
        int tileLeft = tile.getX();
        int tileBottom = tile.getY() + tile.getH();
        int tileTop = tile.getY();
        
        // Check which side she was on before
        if(prevRight <= tileLeft)
        {
            // Was on the left, snap to left side
            x = tileLeft - w;
        }
        else if(prevLeft >= tileRight)
        {
            // Was on the right, snap to right side
            x = tileRight;
        }
        else if(prevBottom <= tileTop)
        {
            // Was above, snap to top
            y = tileTop - h;
        }
        else if(prevTop >= tileBottom)
        {
            // Was below, snap to bottom
            y = tileBottom;
        }
    }
    
    // Horizontal wrapping
 public void wrapHorizontal(int worldWidth)
{
    
    if(x + w > worldWidth)  // Right edge exits screen
    {
        x = 0;  // Appear at left edge
    }
    else if(x < 0)  // Left edge exits screen
    {
        x = worldWidth - w;  // Appear at right edge
    }
}
    
    // Getters for other parts of the program to know where Ms. Pacman is
    public double getX()
    {
        return x;
    }
    
    public double getY()
    {
        return y;
    }
    
    public int getW()
    {
        return w;
    }
    
    public int getH()
    {
        return h;
    }
    
    // Setters
    public void setX(double x)
    {
        this.x = x;
    }
    
    public void setY(double y)
    {
        this.y = y;
    }
    
    @Override
    public String toString()
    {
        return "MsPacman (x,y) = (" + x + ", " + y + "), direction = " + direction + ", frame = " + frame;
    }
}
