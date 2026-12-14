import javax.swing.*;
import java.awt.Rectangle;

public class Missile {
 protected int x,y,speed,width,height; ////ai help asked it to explain inheritance taught me that i was doing it right but I needed to change it to protected
 protected ImageIcon pic;

 public Missile(int x, int y, int speed, int width, int height, ImageIcon pic) {
  this.x = x;
  this.y = y;
  this.speed = speed;
  this.width = width;
  this.height = height;
  this.pic = pic;
}

public Rectangle getBounds() {
  return new Rectangle(x,y,width,height);
}
public boolean hit(Ship s){
  return getBounds().intersects(s.getBounds());
}
public void move() {
  y-=speed;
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
public int getSpeed() {
  return speed;
}
public void setSpeed(int speed) {
  this.speed = speed;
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
}
