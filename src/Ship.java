import javax.swing.*;
public class Ship {
protected int x,y, dx,width,height, health;
 protected ImageIcon pic;

public Ship(int x, int y, int dx, ImageIcon pic, int width, int height, int health){
  this.x = x;
  this.y = y;
  this.dx = dx;
  this.pic = pic;
  this.width = width;
  this.height = height;
  this.health = health;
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
