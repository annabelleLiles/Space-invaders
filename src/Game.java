
import javax.swing.*;

import java.awt.*;
import java.awt.image.BufferedImage; 
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*; 



public class Game  extends JPanel implements Runnable, KeyListener{

	
	private BufferedImage back; 
	private int key;
	private ArrayList <Brick> brickList;
	private Paddle player;
	private Ball ball;
	private boolean start;
	private boolean reset;
	private Image ballImage;
	private int lives;
	private ImageIcon background;
	private boolean lose;
	private boolean win;

	
	
	public Game() {
		new Thread(this).start();	
		this.addKeyListener(this);
		key =-1; 
		brickList = setBrick();
		player = new Paddle(600,700,120,20);
		ball = new Ball(700,500,50,50);
		start = false;
		reset = false;
		ballImage = new ImageIcon("/Users/s1932257/Downloads/BrickBreaker-2/src/Ball1.png").getImage();
		lives = 5;
		win = false;
		lose = false;
		background = new ImageIcon("/Users/s1932257/Downloads/BrickBreaker-2/src/Waves.jpg");
		SoundManager.preloadClip("brickHit","/Users/s1932257/Downloads/BrickBreaker-2/src/pongbounce.wav");

	
	}
	public ArrayList <Brick> setBrick() {
		ArrayList <Brick> temp = new ArrayList<Brick>();
		for(int rows = 0; rows<7; rows++) { //rows
			for(int col = 0; col <14; col++){ //columns
				int x = col * 100;
				int y = rows * 50;
			boolean black = rows == 0 || col == 0 || col == 13;
			Color color = black ? Color.BLACK : Color.GRAY;
			temp.add(new Brick(x,y,color));
			}
		}
		
		///temp.add for any addition bricks
		return temp;

	}
	private void updateGame() {
		if(!start || lose) {
			return;
		}
	ball.move(); 
	ball.collision(player); //checks whether the ball hit the paddle 
				//checks bricks from the end so removing one doesn’t shift the indexes of the bricks we haven’t checked yet.
	for(int i = brickList.size() - 1; i >= 0; i--) {
		if(ball.collision(brickList.get(i))) {
		brickList.remove(i);
		SoundManager.playPreloadedClip("brickHit");
		break; // removes only on brick this frame
}
	}
if(brickList.isEmpty()) {
	win = true;
	lose = true;
}
if(ball.getY() > getHeight()) {
	lives--;
	if(lives <= 0) {
		lives = 0;
		lose = true;
		win = false;
	} else {
		ball.resetBall();
		start = false;
	}
}
}

	public Color getRandomColor() {
		int r = (int)(Math.random()*256);
		int g = (int)(Math.random()*256);
		int b = (int)(Math.random()*256);

		return new Color(r,g,b);
	}
	
	
	public void run()
	   {
	   	try
	   	{
	   		while(true)
	   		{
	   		   Thread.currentThread().sleep(5);
	            repaint();
	         }
	      }
	   		catch(Exception e)
	      {
	      }
	  	}
	

	
	
	
	public void paint(Graphics g){
		
		Graphics2D twoDgraph = (Graphics2D) g; 
		if( back ==null)
			back=(BufferedImage)( (createImage(getWidth(), getHeight()))); 
		

		Graphics g2d = back.createGraphics();
	
		g2d.clearRect(0,0,getSize().width, getSize().height);
		updateGame();
		g2d.setFont( new Font("Serif", Font.BOLD, 50));
		g2d.drawImage(background.getImage(),0,0,getWidth(),getHeight(),this);
		for(int i=0; i<brickList.size(); i++) {
			g2d.setColor(brickList.get(i).getBrickColor());
			g2d.fillRect(brickList.get(i).getX(),brickList.get(i).getY(), brickList.get(i).getWidth(),brickList.get(i).getHeight());
		}
		g2d.fillRect( player.getX(), player.getY(), player.getWidth(), player.getHeight());
		player.movePaddle();
		g2d.drawImage(ballImage, ball.getX(),ball.getY(),ball.getWidth(),ball.getHeight(), this);
		if(ball.getY() > getHeight()) {
			ball.resetBall();
			start = false;
		}
		if(start) {
			ball.setDx(1);
			ball.setDy(1);
		
		}else {
			ball.setDx(0);
			ball.setDy(0);
		}
		g2d.setColor(Color.BLACK);
		g2d.setFont(new Font("Arial", Font.BOLD, 24));
		g2d.drawString("Lives: " + lives, 20, 750);
		if(lose) {
			g2d.setFont(new Font("Arial", Font.BOLD, 60));
			String message = win ? "you winnnn!!!" : "Game over";
			g2d.drawString(message,450,400);
		}


	
		

	
		twoDgraph.drawImage(back, null, 0, 0);

	}
	




	



	//DO NOT DELETE
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}




//DO NOT DELETE
	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		
		key= e.getKeyCode();
		System.out.println(key);
		if(key==65) {
			player.setDx(-2);
		}
		if(key==68){
		player.setDx(2);
		}
		if(key==32 && !start && !lose ) {
			start = true;
			ball.setDx(1);
			ball.setDy(1);
		}
		
		
	}

	//DO NOT DELETE
	@Override
	public void keyReleased(KeyEvent e) {
	if(key==65) {
			player.setDx(0);
		}
		if(key==68){
		player.setDx(0);
		}
		
		
		
		
	}
	
	
	

	
}
