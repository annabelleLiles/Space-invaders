import java.awt.Rectangle;

import javax.swing.*;

public class AlienShip extends Ship {
public Rectangle bounds;
  public AlienShip(int x, int y, int dx, int width, int height, ImageIcon pic, int health) {
    super(x, y,dx,pic, width, height, health);
    this.dx = dx;
    this.health = health;
    bounds = new Rectangle(x, y, width, height);
  }

 @Override
  public void move() {
    x += dx;
  }
  @Override
  public Rectangle getBounds(){
    int padding = 10;
    return new Rectangle(x-padding, y-padding, width+padding*2, height+padding*2);  // this was me and ai tinkering with how to make the missiles have a bigger padding (i kinda disregarded theis after a while it works fine now)
  }

  public int getDx() {
    return dx;
  }

  public void setDx(int dx) {
    this.dx = dx;
  }
}
