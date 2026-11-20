import javax.swing.*;

public class AlienShip extends Ship {

  public AlienShip(int x, int y, int dx, int dy, int width, int height, ImageIcon pic) {
    super(100,400, new ImageIcon("alien1.png"), 40,40);
  } 
  @Override /// learned how to override from ai asked it to explain override to me 
  public void move() {
    x += 1;
  }
}
}
