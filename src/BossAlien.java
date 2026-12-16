import java.awt.*;
import javax.swing.ImageIcon;
public class BossAlien extends AlienShip {
 

    public BossAlien(int x, int y, int dx, int width, int height, ImageIcon pic, int health) {
        super(x, y, dx, width, height, pic, health);
        this.dx = dx;
        this.health = health;
    }



}
