import javax.swing.*;
public class PlayerShip extends Ship {
  private int dx, dy, health;

  public PlayerShip(int x, int y, int dx, int dy, int width, int height, ImageIcon pic, int health){
    super(x, y, dx, pic, width, height, health);
    this.dx = dx;
    this.dy = dy;
    this.health = health;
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
