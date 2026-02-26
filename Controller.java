// Amna Atiq
// 2/23/26
// Assignment 3 -> Ms. Pacman with Collision Detection

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class Controller implements MouseListener, MouseMotionListener, KeyListener
{
    private Model model;
    private View view;
    private boolean keepGoing;
    
    // Arrow key states
    private boolean keyRight;
    private boolean keyLeft;
    private boolean keyUp;
    private boolean keyDown;
    
    public Controller(Model m)
    {
        model = m;
        keepGoing = true;
        keyRight = false;
        keyLeft = false;
        keyUp = false;
        keyDown = false;
    }
    
    public void setView(View v)
    {
        view = v;
    }
    
    public boolean update()
    {
        // Move MsPacman based on arrow keys
        MsPacman msPacman = model.getMsPacman();
        msPacman.stopMoving();
        
        if(keyRight)
        {
            msPacman.moveRight();
        }
        if(keyLeft)
        {
            msPacman.moveLeft();
        }
        if(keyUp)
        {
            msPacman.moveUp();
        }
        if(keyDown)
        {
            msPacman.moveDown();
        }
        
        return keepGoing;
    }
    
    // Mouse events
    @Override
    public void mousePressed(MouseEvent e)
    {
        // Only handle mouse input when in edit mode
        if(!view.isEditMode())
        {
            return;
        }
        
        // Adjust click position for scroll
        int adjustedY = e.getY() + view.getScrollPos();
        
        if(view.isAddMapItem())
        {
            // Add mode - add a tile
            model.addTile(e.getX(), adjustedY);
        }
        else
        {
            // Remove mode - remove a tile
            model.removeTileAt(e.getX(), adjustedY);
        }
    }
    
    @Override
    public void mouseReleased(MouseEvent e) 
    {
        // Do nothing
    }
    
    @Override
    public void mouseEntered(MouseEvent e) 
    {
        // Do nothing
    }
    
    @Override
    public void mouseExited(MouseEvent e) 
    {
        // Do nothing
    }
    
    @Override
    public void mouseClicked(MouseEvent e) 
    {
        // Do nothing
    }
    
    // Mouse motion events (for dragging)
    @Override
    public void mouseDragged(MouseEvent e)
    {
        // Only handle when in edit mode
        if(!view.isEditMode())
        {
            return;
        }
        
        // Adjust position for scroll
        int adjustedY = e.getY() + view.getScrollPos();
        
        if(view.isAddMapItem())
        {
            // Add tiles while dragging
            model.addTile(e.getX(), adjustedY);
        }
        else
        {
            // Remove tiles while dragging
            model.removeTileAt(e.getX(), adjustedY);
        }
    }
    
    @Override
    public void mouseMoved(MouseEvent e)
    {
        // Do nothing
    }
    
    // Keyboard events
    @Override
    public void keyPressed(KeyEvent e)
    {
        // Handle arrow keys
        int code = e.getKeyCode();
        if(code == KeyEvent.VK_RIGHT)
        {
            keyRight = true;
        }
        if(code == KeyEvent.VK_LEFT)
        {
            keyLeft = true;
        }
        if(code == KeyEvent.VK_UP)
        {
            keyUp = true;
        }
        if(code == KeyEvent.VK_DOWN)
        {
            keyDown = true;
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e)
    {
        char c = Character.toLowerCase(e.getKeyChar());
        int code = e.getKeyCode();
        
        // Release arrow keys
        if(code == KeyEvent.VK_RIGHT)
        {
            keyRight = false;
        }
        if(code == KeyEvent.VK_LEFT)
        {
            keyLeft = false;
        }
        if(code == KeyEvent.VK_UP)
        {
            keyUp = false;
        }
        if(code == KeyEvent.VK_DOWN)
        {
            keyDown = false;
        }
        
        // Quit commands (work regardless of edit mode)
        if(c == 'q' || code == KeyEvent.VK_ESCAPE)
        {
            keepGoing = false;
            return;
        }
        
        // Save command
        if(c == 's')
        {
            Json savemap = model.marshal();
            savemap.save("map.json");
            System.out.println("Map saved to map.json");
            return;
        }
        
        // Load command
        if(c == 'l')
        {
            try
            {
                Json loadmap = Json.load("map.json");
                model.unmarshal(loadmap);
                System.out.println("Map loaded from map.json");
            }
            catch(Exception ex)
            {
                System.out.println("Could not load map.json");
            }
            return;
        }
        
        // Edit mode toggle
        if(c == 'e')
        {
            view.toggleEditMode();
            System.out.println("Edit mode: " + view.isEditMode());
            return;
        }
        
        // Clear map (only in edit mode)
        if(c == 'c')
        {
            if(view.isEditMode())
            {
                model.clearAllTiles();
                System.out.println("Map cleared");
            }
            return;
        }
        
        // Add mode (only in edit mode)
        if(c == 'a')
        {
            if(view.isEditMode())
            {
                view.setAddMapItem(true);
                System.out.println("Add tile mode");
            }
            return;
        }
        
        // Remove mode (only in edit mode)
        if(c == 'r')
        {
            if(view.isEditMode())
            {
                view.setAddMapItem(false);
                System.out.println("Remove tile mode");
            }
            return;
        }
    }
    
    @Override
    public void keyTyped(KeyEvent e)
    {
        // Do nothing
    }
}
