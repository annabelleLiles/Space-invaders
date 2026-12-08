import javax.swing.*;
public class PlayerShip extends Ship {
  private int dx, dy;

  public PlayerShip(int x, int y, int dx, int dy, int width, int height, ImageIcon pic){
    super(x, y, dx, pic, width, height);
    this.dx = dx;
    this.dy = dy;
  }

  @Override
  public void move() {
    x += dx;
    y += dy;
  }

  public int getDx() {
    return dx;
  }

  public void setDx(int dx) {
    this.dx = dx;
  }

  public int getDy() {
    return dy;
  }

  public void setDy(int dy) {
    this.dy = dy;
  }
}
