// Amna Atiq
// 2/23/26
// Assignment 3 -> Ms. Pacman with Collision Detection

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class Tile
{
    // Static image shared by all tiles
    private static BufferedImage tileImage = null;
    
    private int x;
    private int y;
    private int w;
    private int h;
    

    public Tile(int x, int y)
    {
        this.x = x;
        this.y = y;
        this.w = 45;
        this.h = 45;
        
        // Lazy-load image if not already loaded
        if(tileImage == null)
        {
            loadImage();
        }
    }
    
    // loads from JSON
    public Tile(Json json)
    {
        this.x = (int)json.getLong("x");
        this.y = (int)json.getLong("y");
        this.w = (int)json.getLong("w");
        this.h = (int)json.getLong("h");
        
        // Lazy-load image if not already loaded
        if(tileImage == null)
        {
            loadImage();
        }
    }
    
    // Static method to load the tile image
    private static void loadImage()
    {
        try
        {
            tileImage = ImageIO.read(new File("images/tile.png"));
        }
        catch(Exception e)
        {
            e.printStackTrace(System.err);
            System.exit(1);
        }
    }
    
    // Drawing the tile
    public void draw(Graphics g, int scrollPos)
    {
        if(tileImage != null)
        {
            g.drawImage(tileImage, x, y - scrollPos, w, h, null);
        }
    }
    
    // saves to JSON
    public Json marshal()
    {
        Json json = Json.newObject();
        json.add("x", x);
        json.add("y", y);
        json.add("w", w);
        json.add("h", h);
        return json;
    }
    
    // Check if a click position is on this tile
    public boolean containsPoint(int clickX, int clickY)
    {
        if(clickX >= x && clickX < x + w)
        {
            if(clickY >= y && clickY < y + h)
            {
                return true;
            }
        }
        return false;
    }
    
    
    public int getX()
    {
        return x;
    }
    
    public int getY()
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
    public void setX(int x)
    {
        this.x = x;
    }
    
    public void setY(int y)
    {
        this.y = y;
    }
    
    public void setW(int w)
    {
        this.w = w;
    }
    
    public void setH(int h)
    {
        this.h = h;
    }
    
    @Override
    public String toString()
    {
        return "Tile (x,y) = (" + x + ", " + y + "), w = " + w + ", h = " + h;
    }
}
