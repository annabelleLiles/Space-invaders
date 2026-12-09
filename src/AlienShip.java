import javax.swing.*;

public class AlienShip extends Ship {
  private int dx;

  public AlienShip(int x, int y, int dx, int width, int height, ImageIcon pic, int health) {
    super(x, y,dx,pic, width, height, health);
    this.dx = dx;
    this.health = health;
  }

 @Override
  public void move() {
    x += dx;
  }

  public int getDx() {
    return dx;
  }

  public void setDx(int dx) {
    this.dx = dx;
  }
}
