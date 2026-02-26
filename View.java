// Amna Atiq
// 2/23/26
// Assignment 3 -> Ms. Pacman with Collision Detection

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class View extends JPanel
{
    private Model model;
    private int scrollPos;
    private boolean editMode;
    private boolean addMapItem;
    
    public View(Controller c, Model m)
    {
        this.model = m;
        c.setView(this);
        this.scrollPos = 0;
        this.editMode = false;
        this.addMapItem = true;
    }
    
    @Override
    public void paintComponent(Graphics g)
    {
        // Draw background
        g.setColor(new Color(0, 0, 0)); // Black background
        g.fillRect(0, 0, this.getWidth(), this.getHeight());
        
        // Update camera to follow MsPacman
        updateCamera();
        
        // Draw all tiles using their own draw method
        for(int i = 0; i < model.getTileCount(); i++)
        {
            Tile tile = model.getTile(i);
            tile.draw(g, scrollPos);
        }
        
        // Draw MsPacman using her own draw method
        MsPacman msPacman = model.getMsPacman();
        msPacman.draw(g, scrollPos);
        
        // Draw edit mode indicator in top-left corner
        if(editMode)
        {
            // Draw background box
            if(addMapItem)
            {
                g.setColor(new Color(0, 255, 0)); // Green for add mode
            }
            else
            {
                g.setColor(new Color(255, 0, 0)); // Red for remove mode
            }
            g.fillRect(0, 0,60, 60);
        }
    }
    
    // Update camera to follow MsPacman vertically
    private void updateCamera()
    {
        MsPacman msPacman = model.getMsPacman();
        int viewHeight = this.getHeight();
        
        // Center camera on MsPacman's Y position
        scrollPos = (int)(msPacman.getY() - viewHeight / 2);
        
        // Limit camera bounds
        if(scrollPos < 0)
        {
            scrollPos = 0;
        }
        if(scrollPos > Game.WORLD_HEIGHT - Game.VIEW_HEIGHT)  // Max scroll
         {
    scrollPos = Game.WORLD_HEIGHT - Game.VIEW_HEIGHT;
         }
    }
    
    // Get the current scroll position (for adjusting mouse clicks)
    public int getScrollPos()
    {
        return scrollPos;
    }
    
    // Toggle edit mode
    public void toggleEditMode()
    {
        editMode = !editMode;
        if(editMode)
        {
            addMapItem = true; // Default to add mode when entering edit mode
        }
    }
    
    // Set add map item mode
    public void setAddMapItem(boolean add)
    {
        addMapItem = add;
    }
    
    // Check if in edit mode
    public boolean isEditMode()
    {
        return editMode;
    }
    
    // Check if in add mode
    public boolean isAddMapItem()
    {
        return addMapItem;
    }
}
