import javax.swing.*;
import java.awt.Rectangle;
public class Ship {
protected int x,y, dx,width,height, health;
 protected ImageIcon pic;
 private Rectangle bounds;

public Ship(int x, int y, int dx, ImageIcon pic, int width, int height, int health){
  this.x = x;
  this.y = y;
  this.dx = dx;
  this.pic = pic;
  this.width = width;
  this.height = height;
  this.health = health;
}

public Rectangle getBounds() {      ///// had to figure out the collsion effects
  bounds = new Rectangle(x,y,width,height);
  return bounds;
}
public int getHealth() {
  return health;
}
public void setHealth(int health) {
  this.health = health;
}
public void takeDamage(int amount){
  health -= amount;
}
public boolean isDead(){
  return health <= 0;
}
public void move(){
  x+=dx;
  if(x<=0)
    x=0;
  
  if(x+width>1900)
    x=(1900-width);
  

}

  public int getX() {
    return x;
  }


  public void setX(int x) {
    this.x = x;
  }


  public int getY() {
    return y;
  }


  public void setY(int y) {
    this.y = y;
  }


  public int getWidth() {
    return width;
  }


  public void setWidth(int width) {
    this.width = width;
  }


  public int getHeight() {
    return height;
  }


  public void setHeight(int height) {
    this.height = height;
  }


  public ImageIcon getPic() {
    return pic;
  }


  public void setPic(ImageIcon pic) {
    this.pic = pic;
  }
  public int getDx() {
    return dx;
  }
  public void setDx(int dx) {
    this.dx = dx;
  }
}
