import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Game extends JPanel implements ActionListener {
    private static final int screenWidth = 1000;
    private static final int screenHeight = 600;
    private static final double moveSpeed = 4.0;
    private static final double diagonalMoveSpeed = moveSpeed / Math.sqrt(2);
    
    private ArrayList<Square> squares;

	private boolean upKey, leftKey, downKey, rightKey;

    private final Timer timer;

    public Game() {
        // Create a Timer that triggers an ActionEvent every 10 milliseconds
        timer = new Timer(10, this);
        timer.start(); // Start the animation timer
        this.addKeyListener(new KeyInput(this));
        this.setFocusable(true);
        
        ArrayList<Road> roads = new ArrayList<Road>();
        roads.add(new Road(screenHeight/2, 1, 48, Square.SIZE));
        roads.add(new VerticalRoad(400, 48, Square.SIZE));
        roads.add(new VerticalRoad(721, 48, Square.SIZE));
        roads.add(new Road(100, 0.5, 48, Square.SIZE));
        
        squares = new ArrayList<Square>();
        for(int i = 0; i < screenWidth; i += Square.SIZE) {
        	for(int j = 0; j < screenHeight; j += Square.SIZE) {
        		boolean isInRoad = false;
        		for(Road road : roads) {
        			if (road.isInRoad(i, j, Square.SIZE) ) {
        				isInRoad = true;
        				break;
        			}
        		}
        		if (isInRoad) {
        			squares.add(new Pavement(i, j));
        		} else {
        			squares.add(new Grass(i, j));
        		}
        	}
        }
    }
    
    public void setLeft(boolean input)
	{
		leftKey = input;
	}
	public void setRight(boolean input)
	{
		rightKey = input;
	}
	public void setUp(boolean input)
	{
		upKey = input;
	}
	public void setDown(boolean input)
	{
		downKey = input;
	}

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Clear the previous drawing
        for(Square s : squares) {
        	s.draw(g);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    	if (upKey && downKey && leftKey && rightKey) {
    		
    	} else if (upKey && leftKey && rightKey) {
    		Square.CURRENT_OFFSET_Y -= moveSpeed;
    	} else if (upKey && leftKey && downKey) {
    		Square.CURRENT_OFFSET_X += moveSpeed;
    	} else if (leftKey && downKey && rightKey) {
    		Square.CURRENT_OFFSET_Y += moveSpeed;
    	} else if (downKey && leftKey && upKey) {
    		Square.CURRENT_OFFSET_X -= moveSpeed;
    	} else if (downKey && upKey) {
    		
    	} else if (rightKey && leftKey) {
    		
    	} else if (upKey && leftKey) {
    		Square.CURRENT_OFFSET_X += diagonalMoveSpeed;
    		Square.CURRENT_OFFSET_Y -= diagonalMoveSpeed;
    	} else if (leftKey && downKey) {
    		Square.CURRENT_OFFSET_X += diagonalMoveSpeed;
    		Square.CURRENT_OFFSET_Y += diagonalMoveSpeed;		
    	} else if (downKey && rightKey) {
    		Square.CURRENT_OFFSET_X -= diagonalMoveSpeed;
    		Square.CURRENT_OFFSET_Y += diagonalMoveSpeed;
    	} else if (rightKey && upKey) {
    		Square.CURRENT_OFFSET_X -= diagonalMoveSpeed;
    		Square.CURRENT_OFFSET_Y -= diagonalMoveSpeed;
    	} else if (upKey) {
    		Square.CURRENT_OFFSET_Y -= moveSpeed;
    	} else if (rightKey) {
    		Square.CURRENT_OFFSET_X += moveSpeed;
    	} else if (downKey) {
    		Square.CURRENT_OFFSET_Y += moveSpeed;
    	} else if (leftKey) {
    		Square.CURRENT_OFFSET_X -= moveSpeed;
    	}
        repaint(); // Request the JPanel to be redrawn
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snow Shovel World");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Game g = new Game();
        frame.add(g);
        frame.setSize(screenWidth, screenHeight);
        frame.setLocationRelativeTo(null); 
        frame.setVisible(true);
        g.requestFocusInWindow();
    }
}