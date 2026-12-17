import javax.swing.*;

import java.awt.*;
import java.awt.image.BufferedImage; 
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*; 



public class Game  extends JPanel implements Runnable, KeyListener, MouseListener, MouseMotionListener{

	
	private BufferedImage back; 
	private int key, count;
	private char screen;
	private ArrayList <AlienShip> aliens;
	private PlayerShip player;
	private PlayerShip player2;
	private ArrayList <ShipMissile> playerMissiles;
	private ArrayList <AlienMissile> alienMissiles;
	private ImageIcon background;
	private ImageIcon win;
	private ImageIcon lose;
	private ImageIcon extraLevel;
	private ImageIcon start;
	private ImageIcon alienPic1;
	private ImageIcon alienPic2;
	private ImageIcon alienPic3;
	private ImageIcon Bosspic;
	private ImageIcon alienMissile;
	private ImageIcon playerMissile;


	
	
	
	public Game() {
		new Thread(this).start();	
		this.addKeyListener(this);
		this.addMouseListener(this);
		this.addMouseMotionListener(this);
		count = 0;
	
		screen = 'S';
		player = new PlayerShip(650,500,0,0,100,100,new ImageIcon("playerspaceship.png"),5);
		player2 = new PlayerShip(500,500,2,0,100,100,new ImageIcon("Player2.png"),5);
		extraLevel = new ImageIcon("ExtraLevel.png");
		aliens = new ArrayList<AlienShip>();
		playerMissiles = new ArrayList<ShipMissile>();
		alienMissiles = new ArrayList<AlienMissile>();	
		background = new ImageIcon("Background.jpg");
		win = new ImageIcon("win.png");
		lose = new ImageIcon("lose.png");
		start = new ImageIcon("start.png");
		alienPic1 = new ImageIcon("alien1.png");
		alienPic2 = new ImageIcon("alien2.png");
		alienPic3 = new ImageIcon("alien3.png");
		Bosspic = new ImageIcon("bossalien.png");
		alienMissile = new ImageIcon("/Users/s1932257/Space-invaders-2/alienblaster.png");
		playerMissile = new ImageIcon("/Users/s1932257/Space-invaders-2/shipblaster.png");

	}
	
	
	
	public void run()
	   {
	   	try
	   	{
	   		while(true)
	   		{
	   		   Thread.currentThread().sleep(2);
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
					g2d.drawImage(start.getImage(),0,0,getWidth(),getHeight(), this);
					break;
				case 'G':
					g2d.drawImage(background.getImage(),0,0,getWidth(),getHeight(), this);
					count++;
					if(count % 300 == 0) fireAlienMissile();  ///// I was confused on how to make the missles fire slower so I asked ai for help and it told me about this
					g2d.setFont(new Font ("Broadway", Font.BOLD, 30));
					g2d.setColor(Color.BLACK);
					g2d.drawString("health: "+ player.getHealth(),100, 500);
					movealiens();
					drawplayer(g2d);
					drawaliens(g2d);
					updatePlayerMissiles(g2d);
					updateAlienMissiles(g2d);
					if (aliens.isEmpty()) {
						aliens = getaliens2();
          				screen = 'M';
       					 }
					if(player.getHealth() == 0){
					screen = 'L';	
					}
					
					break;
			
		
				case 'M':
					g2d.drawImage(background.getImage(),0,0,getWidth(),getHeight(), this);
					count++;
					if(count % 300 == 0) fireAlienMissile();
					g2d.setFont(new Font ("Broadway", Font.BOLD, 30));
					g2d.setColor(Color.BLACK);
					g2d.drawString("health: "+ player.getHealth(),100, 500);
					movealiens();
					drawplayer(g2d);
					drawaliens(g2d);
					updatePlayerMissiles(g2d);
					updateAlienMissiles(g2d);
					if (aliens.isEmpty()) {
					aliens = getaliens3();
                   screen = 'B';
                   }
				   if(player.getHealth() == 0){
					screen = 'L';	
					}
					break;
				case 'B':
					g2d.drawImage(background.getImage(),0,0,getWidth(),getHeight(), this);
					count++;
					if(count % 250 == 0) fireAlienMissile();
					g2d.setFont(new Font ("Broadway", Font.BOLD, 30));
					g2d.setColor(Color.BLACK);
					g2d.drawString("health: "+ player.getHealth(),100, 500);
					movealiens();
					drawplayer(g2d);
					drawaliens(g2d);
					updatePlayerMissiles(g2d);
					updateAlienMissiles(g2d);
					if (aliens.isEmpty()) {
						aliens = getaliens4();
                     screen = 'O';
                     }
					 if(player.getHealth() == 0){
					screen = 'L';	
					}
					break;
				case 'O':
					g2d.drawImage(background.getImage(),0,0,getWidth(),getHeight(), this);
					count++;
					if(count % 250 == 0) fireAlienMissile();
					g2d.setFont(new Font ("Broadway", Font.BOLD, 30));
					g2d.setColor(Color.BLACK);
					g2d.drawString("health: "+ player.getHealth(),100, 500);
					movealiens();
					drawplayer(g2d);
					drawaliens(g2d);
					updatePlayerMissiles(g2d);
					updateAlienMissiles(g2d);
					if (aliens.isEmpty()) {
					screen = 'W';
       				 }
					 if(player.getHealth() == 0){
					screen = 'L';	
					}
					break;
				case 'R':
				g2d.drawImage(extraLevel.getImage(), 0, 0, getWidth(), getHeight(), this);
					break;
				case 'T':
					g2d.drawImage(background.getImage(),0,0,getWidth(),getHeight(), this);
					count++;
					if(count % 250 == 0) fireAlienMissile();
					g2d.setFont(new Font ("Broadway", Font.BOLD, 30));
					g2d.setColor(Color.gray);
					g2d.drawString("health: "+ player.getHealth(),100, 500);
					movealiens();
					drawplayer(g2d);
					drawplayer2(g2d);
					drawaliens(g2d);
					
					updatePlayerMissiles(g2d);
					updateAlienMissiles(g2d);

					if (aliens.isEmpty()) {
					screen = 'W';
       				 }
					  if(player.getHealth() == 0){
					screen = 'L';	
					}
					break;
					
				case 'W':
					g2d.drawImage(win.getImage(),0,0,getWidth(),getHeight(), this);
					break;
				case 'L':
					g2d.drawImage(lose.getImage(),0,0,getWidth(),getHeight(), this);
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
		if(player.getHealth() <= 2){
			g2d.drawImage(player.getPic().getImage(), getWingManX(), player.getY(), player.getWidth(), player.getHeight(), this);
		}
		}
		public void drawplayer2(Graphics g2d){
			g2d.drawImage(player2.getPic().getImage(), player2.getX(), player2.getY(), player2.getWidth(), player2.getHeight(), this);
		}
		public void drawaliens(Graphics g2d){
			for(AlienShip AlienShip: aliens){
				g2d.drawImage(AlienShip.getPic().getImage(), AlienShip.getX(), AlienShip.getY(), AlienShip.getWidth(), AlienShip.getHeight(), this);
				
			}
		}
		public void movealiens(){
			for (AlienShip AlienShip: aliens){
				AlienShip.move();
			}
			for( AlienShip AlienShip: aliens){
				if(AlienShip.getX() <= 0 || AlienShip.getX() + AlienShip.getWidth()>= 1400){
					for(AlienShip alien: aliens){
						alien.setDx(-alien.getDx());
						alien.setY(alien.getY() + 10);
					}
					break;
				}
			}
		}

		public ArrayList<AlienShip> getaliens1(){  /// Had help from Maddie because I was really confused on how to even work the aliens
			ArrayList<AlienShip> temp = new ArrayList<>();
			int rows =5;
			int baseX = 700;
			int baseY = 10;
			int spacingX = 50;
			int spacingY = 50;
			for(int i = 0; i < rows; i++) {
				int numShips = i +1;
				int startX = baseX - (numShips -1) * spacingX / 2;
				for(int j = 0; j < numShips; j++) {
					int x = startX + j * spacingX;
					int y = baseY + i *spacingY;
					ImageIcon alienPic;
					if (i == 0) {
						alienPic = alienPic1;
					} else if (i == 1) {
						alienPic = alienPic2;
					} else {
						alienPic = alienPic3;
					}
					temp.add(new AlienShip(x, y, -1, 40, 40, alienPic, 1));
				}
			}
			return temp;
		}

		public ArrayList<AlienShip> getaliens2() {  // ai helped with thespread out placement I asked it to help me create a different layout for the aliens
			ArrayList<AlienShip> temp = new ArrayList<>();
			int rows =4;
			int baseX = 550;
			int baseY = 30;
			int spacingX = 300;
			int spacingY = 50;
			for(int i = 0; i < rows; i++) {
				int numShips = i +1;
				int startX = baseX - (numShips -1) * spacingX / 2;
				for(int j = 0; j < numShips; j++) {
					int x = startX + j * spacingX;
					int y = baseY + i *spacingY;
					ImageIcon alienPic;
					if (i == 0) {
						alienPic = alienPic1;
					} else if (i == 1) {
						alienPic = alienPic2;
					} else {
						alienPic = alienPic3;
					}
					temp.add(new AlienShip(x, y, 1, 40, 40, alienPic,1));
				}

			}
			return temp;
		}
	
			public void drawaliens2(Graphics g2d){
			for(AlienShip AlienShip: aliens){
				g2d.drawImage(AlienShip.getPic().getImage(), AlienShip.getX(), AlienShip.getY(), AlienShip.getWidth(), AlienShip.getHeight(), this);
				
			}
		}
		public ArrayList<AlienShip> getaliens3() { /// ai helped with the box formation around the boss and the drawing of the boss 
			ArrayList<AlienShip> temp = new ArrayList<>();
			int speed =1;
			temp.add(new  BossAlien(600,20,speed,200,200,Bosspic,7));
			for(int i = 0; i < 4; i++) {
				int y = 40 + i * 60;
				temp.add(new AlienShip(500, y, 1, 40, 40, alienPic1,1));
				temp.add(new AlienShip(550, y, 1, 40, 40, alienPic1,1));
				temp.add(new AlienShip(810, y, 1, 40, 40, alienPic1,1));
				temp.add(new AlienShip(860, y, 1, 40, 40, alienPic1,1));
				}
				for(int j = 0; j < 6; j++) {
					temp.add(new AlienShip(600 +j * 40, 240, speed, 40, 40, alienPic2,1));
				}
			
					
				

			
			return temp;
		}
		public void drawaliens3(Graphics g2d){
			for(AlienShip AlienShip: aliens){
				g2d.drawImage(AlienShip.getPic().getImage(), AlienShip.getX(), AlienShip.getY(), AlienShip.getWidth(), AlienShip.getHeight(), this);
				
			}
		}
		public ArrayList<AlienShip> getaliens4() {  // I some how made it so the boss alien and the baby aliens moved in different directions 
			ArrayList<AlienShip> temp = new ArrayList<>();
			int speed =1;
			temp.add(new  BossAlien(600,20,-1,200,200,Bosspic,10));
			for(int i = 0; i < 4; i++) {
				int y = 30 + i * 60;
				temp.add(new AlienShip(500, y, 1, 40, 40, alienPic1,1));
				temp.add(new AlienShip(550, y, 1, 40, 40, alienPic1,1));
				temp.add(new AlienShip(810, y, 1, 40, 40, alienPic1,1));
				temp.add(new AlienShip(860, y, 1, 40, 40, alienPic1,1));
				}
				for(int j = 0; j < 6; j++) {
					temp.add(new AlienShip(600 +j * 40, 240, speed, 40, 40, alienPic2,1));
				}
			
					
				

			
			return temp;
		}
		public void drawaliens5(Graphics g2d){
			for(AlienShip AlienShip: aliens){
				g2d.drawImage(AlienShip.getPic().getImage(), AlienShip.getX(), AlienShip.getY(), AlienShip.getWidth(), AlienShip.getHeight(), this);
				
			}
		}
public ArrayList<AlienShip> getaliens5() {
    ArrayList<AlienShip> temp = new ArrayList<>();

    int centerX = 700;
    int startY = 40;
    int spacingX = 55;
    int spacingY = 50;

    // Top row
    temp.add(new AlienShip(centerX, startY, 1, 40, 40, alienPic1, 1));

    // Second row
    temp.add(new AlienShip(centerX - spacingX, startY + spacingY, 1, 40, 40, alienPic2, 1));
    temp.add(new AlienShip(centerX + spacingX, startY + spacingY, 1, 40, 40, alienPic2, 1));

    // Third row
    temp.add(new AlienShip(centerX - 2 * spacingX, startY + 2 * spacingY, 1, 40, 40, alienPic3, 1));
    temp.add(new AlienShip(centerX - spacingX, startY + 2 * spacingY, 1, 40, 40, alienPic1, 1));
    temp.add(new AlienShip(centerX + spacingX, startY + 2 * spacingY, 1, 40, 40, alienPic1, 1));
    temp.add(new AlienShip(centerX + 2 * spacingX, startY + 2 * spacingY, 1, 40, 40, alienPic3, 1));

    // Bottom row
    temp.add(new AlienShip(centerX - 3 * spacingX, startY + 3 * spacingY, 1, 40, 40, alienPic2, 1));
    temp.add(new AlienShip(centerX - 2 * spacingX, startY + 3 * spacingY, 1, 40, 40, alienPic1, 1));
    temp.add(new AlienShip(centerX - spacingX, startY + 3 * spacingY, 1, 40, 40, alienPic3, 1));
    temp.add(new AlienShip(centerX + spacingX, startY + 3 * spacingY, 1, 40, 40, alienPic3, 1));
    temp.add(new AlienShip(centerX + 2 * spacingX, startY + 3 * spacingY, 1, 40, 40, alienPic1, 1));
    temp.add(new AlienShip(centerX + 3 * spacingX, startY + 3 * spacingY, 1, 40, 40, alienPic2, 1));

    return temp;
}
		public void drawaliens4(Graphics g2d){
			for(AlienShip AlienShip: aliens){
				g2d.drawImage(AlienShip.getPic().getImage(), AlienShip.getX(), AlienShip.getY(), AlienShip.getWidth(), AlienShip.getHeight(), this);
				
			}
		}
		
		
		
		public void updatePlayerMissiles(Graphics g2d){  // I so confused on this part so Maddie helped me understand the gists of it and then ai helped mactually put that into my code 
			for(int i = playerMissiles.size() - 1; i>= 0; i-- ){
				ShipMissile missile = playerMissiles.get(i);
				missile.move();
				g2d.drawImage(missile.getPic().getImage(), missile.getX(), missile.getY(), missile.getWidth(), missile.getHeight(), this);
			if(missile.getY() + missile.getHeight()< 0 ){
				playerMissiles.remove(i);
				
				
				continue;
			}
			for(int j = aliens.size() - 1; j>= 0; j--){
				AlienShip alien = aliens.get(j);
				if(missile.hit(alien)){
					playerMissiles.remove(i);
					System.out.println("Hit alien at " + alien.getX() + ", " + alien.getY()); //// i was having diffcultly making the boss have more health and not killing the boss in one shot so I ask ai to help me (also at one point me other aliens werent removing but I actually fixed tha myself)

					if(alien instanceof BossAlien){
						alien.takeDamage(1);
						if(alien.isDead()){
							aliens.remove(j);
						}
					}else{
						aliens.remove(j);
						}
					}
					
					break;
					
				}
			}
			}
		
		
		public void fireAlienMissile(){  // aihelped me to figure out how to get the aliens toshoot At the player
			if(aliens.isEmpty()) return;
			AlienShip shooter = aliens.get((int)(Math.random() * aliens.size()));
			int mx = shooter.getX()+ shooter.getWidth() / 2 - 5;
			alienMissiles.add(new AlienMissile(mx, shooter.getY() + shooter.getHeight(), 1, 30, 50, new ImageIcon("alienblaster.png")));

		}
		public void updateAlienMissiles(Graphics g2d){
			for(int i = alienMissiles.size() - 1; i>= 0; i--){
				AlienMissile missile = alienMissiles.get(i);
				missile.move();
				g2d.drawImage(missile.getPic().getImage(), missile.getX(), missile.getY(), missile.getWidth(), missile.getHeight(), this);
				 if(missile.getY()> getHeight()){
					alienMissiles.remove(i);
				continue;
				 }
				if(missile.hit(player)){
					alienMissiles.remove(i);
					player.takeDamage(1);
					player2.takeDamage(1);
				}
				else if(screen == 'T' && missile.hit(player2)){
					alienMissiles.remove(i);
					player2.takeDamage(1);
				}
					if(player.isDead()){
						screen = 'L';
					}
				}
			

		}
		public void moveAliens(){
			if(count % 2 != 0) return;
			for(AlienShip AlienShip: aliens){
				AlienShip.move();
			}
			for(AlienShip AlienShip: aliens){
				if(AlienShip.getX() <= 0 || AlienShip.getX() + AlienShip.getWidth() >= getWidth()) {
				for(AlienShip alien : aliens){
					alien.setDx(-alien.getDx());
					alien.setY(alien.getY() + 10);
				}	
				break;
			}
		}
			
			
		}
	private void reset(){
		player.setX(650);
		player.setY(500);
		player.setHealth(5);
		
		playerMissiles.clear();
		alienMissiles.clear();
		count = 0;
		
	}
	private boolean isPlaying(){
		return screen == 'G' || screen == 'M' || screen == 'B' || screen == 'O';
	}
	private int getWingManX(){
		return getWidth()- player.getX() - player.getWidth();          /////For all of these I used ai to help me achieve making a wingman when lives get 2 and making a together level when you win the whole game so you can play with another person
	}
	private void firefor(PlayerShip player2){
		int mx = player2.getX() + player2.getWidth() / 2 - 20;
		playerMissiles.add(new ShipMissile(mx, player2.getY(), 6, 30, 50, new ImageIcon("shipblaster.png") ));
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
		System.out.println("key=" + key + ", screen =" + screen);
		if(key == 82 && (screen == 'S' || screen == 'L' )){
			reset();
		} 
		if(key == 32){
			screen = 'G';
			player.setHealth(5);
			aliens = getaliens1();
		}
		if(key == 67 && isPlaying()){
			player.setHealth(Math.min(100, player.getHealth() + 25));
		}if (screen == 'W'){
			if(key == 84){
				screen = 'R';
				System.out.println(" Now showing info screen" + screen);
			} else if (key == 82){
				reset();
			}
			return;
		}
		if(screen == 'R' && key == 76){
		
				aliens = getaliens5();
				playerMissiles.clear();
				alienMissiles.clear();
				count = 0;
				screen = 'T';
				System.out.println(" Now showing extra level screen" + screen);
			
return;
			}
			
		
		
	
		if(key == 37){
			player2.setX(Math.max(0, player2.getX() - 20));
		}
		else if(key == 39){
			player2.setX(Math.min(getWidth() - player2.getWidth(), player2.getX() + 20));
		} else if( key ==40){
			firefor(player2);
		}
		if(key == 73){
			screen = 'W';
		}
	} 	 

	//DO NOT DELETE
	@Override
	public void keyReleased(KeyEvent e) {

	}
	@Override
	public void mouseMoved(MouseEvent e) {
		player.setX(e.getX()-player.getWidth()/2);
	}



	@Override
	public void mouseDragged(MouseEvent e) {
		player.setX(e.getX());
	}



	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		///throw new UnsupportedOperationException("Unimplemented method 'mouseClicked'");
	}



	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		///throw new UnsupportedOperationException("Unimplemented method 'mouseEntered'");
	}



	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		////throw new UnsupportedOperationException("Unimplemented method 'mouseExited'");
	}



	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		////throw new UnsupportedOperationException("Unimplemented method 'mousePressed'");
		if(screen == 'S' || screen == 'L' || screen == 'W') return; // needed help firing the missiles so I asked aiwhat I wasdoing wrong
		int mx = player.getX() + player.getWidth() / 2 - 5;
		playerMissiles.add(new ShipMissile(mx, player.getY(), 6, 30, 50, new ImageIcon("shipblaster.png") ));
		if(player.getHealth() <= 2){
		int wingmanx = getWingManX() + player.getWidth() / 2 - 5;
		playerMissiles.add(new ShipMissile(wingmanx, player.getY(), 3, 30, 50, new ImageIcon("shipblaster.png") ));
	}
	}



	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		////throw new UnsupportedOperationException("Unimplemented method 'mouseReleased'");
	}
			
}
		
		
		
	

	
	

	

