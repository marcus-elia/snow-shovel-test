import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyInput extends KeyAdapter
{
    private Game game;

    public KeyInput(Game inputGame)
    {
        game = inputGame;
    }

    public void keyPressed(KeyEvent e)
    {
        int key = e.getKeyCode();

        if(key == KeyEvent.VK_LEFT)
        {
        	game.setLeft(true);
        }
        if(key == KeyEvent.VK_RIGHT)
        {
        	game.setRight(true);
        }
        if(key == KeyEvent.VK_UP)
        {
        	game.setUp(true);
        }
        if(key == KeyEvent.VK_DOWN)
        {
        	game.setDown(true);
        }
    }

    public void keyReleased(KeyEvent e)
    {
        int key = e.getKeyCode();

        if(key == KeyEvent.VK_LEFT)
        {
        	game.setLeft(false);
        }
        if(key == KeyEvent.VK_RIGHT)
        {
        	game.setRight(false);
        }
        if(key == KeyEvent.VK_UP)
        {
        	game.setUp(false);
        }
        if(key == KeyEvent.VK_DOWN)
        {
        	game.setDown(false);
        }
    }
}