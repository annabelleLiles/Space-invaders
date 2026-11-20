import javax.swing.*;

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
public void move() {
  y-=speed;
}
}
