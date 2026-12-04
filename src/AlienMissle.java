import javax.swing.*;

public class AlienMissile extends Missile {

  public AlienMissile(int x, int y, int speed, int width, int height, ImageIcon pic) {
    super(x, y, speed, width, height, pic);
  }
  @Override 
  public void move() {
    y += speed;
  }
}
