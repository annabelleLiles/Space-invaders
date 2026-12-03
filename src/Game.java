import javax.swing.*;

import java.awt.*;
import java.awt.image.BufferedImage; 
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*; 



public class Game  extends JPanel implements Runnable, KeyListener{

	
	private BufferedImage back; 
	private int key;
	private char screen;
	private ArrayList <AlienShip> aliens;
	private PlayerShip player;
	private ShipMissile playerMissile;
	private AlienMissile alienMissile;
	private ImageIcon background;

	
	
	
	public Game() {
		new Thread(this).start();	
		this.addKeyListener(this);
		screen = 'S';
		player = new PlayerShip(600, 600, 0, 0, 200, 200, new ImageIcon("/Users/s1932257/Downloads/Space invaders/playerspaceship.png"));
		aliens = new ArrayList<AlienShip>();
		background = new ImageIcon("/Users/s1932257/Downloads/Space invaders/Background.jpg");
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
		
		public void screen(Graphics g2d) {
			switch(screen) {
				case 'S':
					g2d.drawImage(background.getImage(),0,0,getWidth(),getHeight(), this);
					break;
				case 'G':
					g2d.drawImage(background.getImage(),0,0,getWidth(),getHeight(), this);
					drawplayer(g2d);
					break;
			}
			


		}
	

	
	
	
	public void paint(Graphics g){
		
		Graphics2D twoDgraph = (Graphics2D) g; 
		if( back ==null)
			back=(BufferedImage)( (createImage(getWidth(), getHeight()))); 
		

		Graphics g2d = back.createGraphics();
	
		g2d.clearRect(0,0,getSize().width, getSize().height);

		screen(g2d);
		twoDgraph.drawImage(back, null, 0, 0);
		}
		public void drawplayer(Graphics g2d){
			g2d.drawImage(player.getPic().getImage(), player.getX(), player.getY(), player.getWidth(), player.getHeight(), this);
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
		if(key==32){
			screen = 'G';
		}
		
		
	}

	//DO NOT DELETE
	@Override
	public void keyReleased(KeyEvent e) {

	}
}
}
