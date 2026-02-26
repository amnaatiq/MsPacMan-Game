// Amna Atiq
// 2/23/26
// Assignment 3 -> Ms. Pacman with Collision Detection

import java.awt.Toolkit;
import javax.swing.JFrame;

public class Game extends JFrame
{
    // World and view dimensions
    public static final int WORLD_WIDTH = 700;
    public static final int WORLD_HEIGHT = 4000;
    public static final int VIEW_WIDTH = 700;
    public static final int VIEW_HEIGHT = 700;
    
    private Model model;
    private View view;
    private Controller controller;
    private boolean keepGoing;
    
    public Game()
    {
        // Initialize MVC components
        model = new Model();
        controller = new Controller(model);
        view = new View(controller, model);
        
        // Set up the window
        this.setTitle("Ms. Pacman");
        this.setSize(VIEW_WIDTH, VIEW_HEIGHT);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.getContentPane().add(view);
        
        // Add listeners
        view.addMouseListener(controller);
        view.addMouseMotionListener(controller);
        this.addKeyListener(controller);
        
        // Make the window visible
        this.setVisible(true);
        
        // Initialize keepGoing
        keepGoing = true;
    }
    
    public void run()
    {
        while(keepGoing)
        {
            // Set previous position FIRST (before any updates)
            model.setPreviousPosition();
            
            // Update controller (handles input)
            keepGoing = controller.update();
            
            // Update model (move objects, collision detection)
            model.update();
            
            // Update view (redraw)
            view.repaint();
            Toolkit.getDefaultToolkit().sync();
            
            // Go to sleep for 50 milliseconds
            try
            {
                Thread.sleep(50);
            }
            catch(Exception e)
            {
                e.printStackTrace();
                System.exit(1);
            }
        }
        
        System.out.println("Goodbye Ms. Pacman!");
        System.exit(0);
    }
    
    public static void main(String[] args)
    {
        Game g = new Game();
        g.run();
    }
}
