// Amna Atiq
// 2/23/26
// Assignment 3 -> Ms. Pacman with Collision Detection
import java.util.ArrayList;
import java.util.Iterator;

public class Model
{
    private ArrayList<Tile> tiles;
    private MsPacman msPacman;
    
    public Model()
    {
        tiles = new ArrayList<Tile>();
        msPacman = new MsPacman(200, 200);
        
        // Auto-load map
        try
        {
            Json json = Json.load("map.json");
            unmarshal(json);
        }
        catch(Exception e)
        {
            System.out.println("Could not load map.json on startup");
        }
    }
    
    public void update()
    {
        // Update MsPacman animation
        msPacman.update();
        
        // Checking collisions with an Iterator
        Iterator<Tile> it = tiles.iterator();
        while(it.hasNext())
        {
            Tile tile = it.next();
            if(msPacman.collidesWith(tile))
            {
                msPacman.fixCollision(tile);
            }
        }
        
        // go through doorways
        msPacman.wrapHorizontal(Game.WORLD_WIDTH);
    }
    
    
    public void setPreviousPosition()
    {
        msPacman.setPreviousPosition();
    }
    
    // Add a tile to the map
    public void addTile(int x, int y)
    {
        // Snap to grid
        int snappedX = Math.floorDiv(x, 45) * 45;
        int snappedY = Math.floorDiv(y, 45) * 45;
        
        // Check if a tile already exists at this position
        if(!tileExistsAt(snappedX, snappedY))
        {
            Tile newTile = new Tile(snappedX, snappedY);
            tiles.add(newTile);
        }
    }
    
    // Check if a tile exists at the given position
    public boolean tileExistsAt(int x, int y)
    {
        for(int i = 0; i < tiles.size(); i++)
        {
            Tile tile = tiles.get(i);
            if(tile.getX() == x && tile.getY() == y)
            {
                return true;
            }
        }
        return false;
    }
    
    // Remove a tile at the clicked position
    public void removeTileAt(int clickX, int clickY)
    {
        for(int i = 0; i < tiles.size(); i++)
        {
            Tile tile = tiles.get(i);
            if(tile.containsPoint(clickX, clickY))
            {
                tiles.remove(i);
                return;
            }
        }
    }
    
    // Clear all tiles
    public void clearAllTiles()
    {
        tiles.clear();
    }
    
    // Get the number of tiles
    public int getTileCount()
    {
        return tiles.size();
    }
    
    // Get a specific tile
    public Tile getTile(int index)
    {
        return tiles.get(index);
    }
    
    // Get MsPacman
    public MsPacman getMsPacman()
    {
        return msPacman;
    }
    
    // Marshal the model to JSON
    public Json marshal()
    {
        Json json = Json.newObject();
        Json jsonTiles = Json.newList();
        
        for(int i = 0; i < tiles.size(); i++)
        {
            Tile tile = tiles.get(i);
            jsonTiles.add(tile.marshal());
        }
        
        json.add("tiles", jsonTiles);
        return json;
    }
    
    // Unmarshal the model from JSON
    public void unmarshal(Json json)
    {
        // Clear existing tiles
        tiles.clear();
        
        // Load tiles from JSON
        Json jsonTiles = json.get("tiles");
        for(int i = 0; i < jsonTiles.size(); i++)
        {
            Json jsonTile = jsonTiles.get(i);
            Tile tile = new Tile(jsonTile);
            tiles.add(tile);
        }
    }
}
