import javax.swing.ImageIcon;

public class PlayerShip extends Ship {  
    public PlayerShip()
    {
        super();
    }
    public PlayerShip(int x, int y, int w, int h)
    {
        super(x, y, new ImageIcon("playerspaceship.png"), w, h);
       
    }
