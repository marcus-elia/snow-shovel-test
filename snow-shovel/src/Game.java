import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Game extends JPanel implements ActionListener {
    private static final int screenWidth = 1000;
    private static final int screenHeight = 600;
    private static final int worldWidth = 3 * screenWidth;
    private static final int worldHeight = worldWidth;
    private static final int worldMinX = -screenWidth;
    private static final int worldMinY = -screenWidth;
    private static final int worldMaxX = 2 * screenWidth;
    private static final int worldMaxY = 2 * screenWidth;
    
    private static final double moveSpeed = 4.0;
    private static final double diagonalMoveSpeed = moveSpeed / Math.sqrt(2);
    
    private Square[][] squares;
    // Squares within the current viewing window
    private int currentMinI, currentMinJ, currentMaxI, currentMaxJ;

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
        
        int tilesWide = worldWidth / Square.SIZE;
        int tilesHigh = worldHeight / Square.SIZE;
        squares = new Square[tilesWide][tilesHigh];
        System.out.println("Array dimensions " + tilesWide + " x " + tilesHigh);
        int x = -worldWidth / 3;
        for(int i = 0; i < squares.length; i++) {
        	int y = -worldHeight / 3;
        	for(int j = 0; j < squares[0].length; j++) {
        		boolean isInRoad = false;
        		for(Road road : roads) {
        			if (road.isInRoad(x, y, Square.SIZE) ) {
        				isInRoad = true;
        				break;
        			}
        		}
        		if (isInRoad) {
        			squares[i][j] = new Pavement(x, y);
        		} else {
        			squares[i][j] = new Grass(x, y);
        		}
        		y += Square.SIZE;
        	}
        	x += Square.SIZE;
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
        for(int i = currentMinI; i <= currentMaxI; i++) {
        	for(int j = currentMinJ; j <= currentMaxJ; j++) {
        		squares[i][j].draw(g);
        	}
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    	if (upKey && downKey && leftKey && rightKey) {
    		
    	} else if (upKey && leftKey && rightKey) {
    		Square.CURRENT_OFFSET_Y += moveSpeed;
    	} else if (upKey && leftKey && downKey) {
    		Square.CURRENT_OFFSET_X += moveSpeed;
    	} else if (leftKey && downKey && rightKey) {
    		Square.CURRENT_OFFSET_Y -= moveSpeed;
    	} else if (downKey && rightKey && upKey) {
    		Square.CURRENT_OFFSET_X -= moveSpeed;
    	} else if (downKey && upKey) {
    		
    	} else if (rightKey && leftKey) {
    		
    	} else if (upKey && leftKey) {
    		Square.CURRENT_OFFSET_X += diagonalMoveSpeed;
    		Square.CURRENT_OFFSET_Y += diagonalMoveSpeed;
    	} else if (leftKey && downKey) {
    		Square.CURRENT_OFFSET_X += diagonalMoveSpeed;
    		Square.CURRENT_OFFSET_Y -= diagonalMoveSpeed;		
    	} else if (downKey && rightKey) {
    		Square.CURRENT_OFFSET_X -= diagonalMoveSpeed;
    		Square.CURRENT_OFFSET_Y -= diagonalMoveSpeed;
    	} else if (rightKey && upKey) {
    		Square.CURRENT_OFFSET_X -= diagonalMoveSpeed;
    		Square.CURRENT_OFFSET_Y += diagonalMoveSpeed;
    	} else if (upKey) {
    		Square.CURRENT_OFFSET_Y += moveSpeed;
    	} else if (rightKey) {
    		Square.CURRENT_OFFSET_X -= moveSpeed;
    	} else if (downKey) {
    		Square.CURRENT_OFFSET_Y -= moveSpeed;
    	} else if (leftKey) {
    		Square.CURRENT_OFFSET_X += moveSpeed;
    	}
    	Square.CURRENT_OFFSET_X = Math.min(worldMaxX - screenWidth, Math.max(worldMinX, Square.CURRENT_OFFSET_X));
    	Square.CURRENT_OFFSET_Y = Math.max(screenHeight - worldMaxY, Math.min(-worldMinY, Square.CURRENT_OFFSET_Y));
    	currentMinI = Math.max(0, (-Square.CURRENT_OFFSET_X - worldMinX) / Square.SIZE);
    	currentMinJ = Math.max(0, (-Square.CURRENT_OFFSET_Y - worldMinY) / Square.SIZE);
    	currentMaxI = Math.min(squares.length - 1, (-Square.CURRENT_OFFSET_X - worldMinX + screenWidth) / Square.SIZE);
    	currentMaxJ = Math.min(squares[0].length - 1, (-Square.CURRENT_OFFSET_Y - worldMinY + screenHeight) / Square.SIZE);
    	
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