import javax.swing.*;
public class Ship {
protected int x,y,width,height;
 protected ImageIcon pic;


public Ship(){
this(0,0,null,40,40);
 }
public Ship(int x, int y, ImageIcon pic, int width, int height){
  this.x = x;
  this.y = y;
  this.pic = pic;
  this.width = width;
  this.height = height;
}
public void move(){
  x+=1;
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
}
