import java.awt.*;
import java.applet.*;
import java.awt.event.*;
import java.util.Random;

public class Game extends GameBase{
	
	int laneWidth = 100;
	
	//Background b = new Background(60, 630);
	
	Random rand = new Random();
	
	Racer player = new Racer(300 - (56/2), 800, 5, 5);
	
	NPC npc0 = new NPC(100 + ((laneWidth*0) + (laneWidth/2) - (56/2)), 0, 1 + rand.nextInt(10));
	NPC npc1 = new NPC(100 + ((laneWidth*1) + (laneWidth/2) - (56/2)), 0, 1 + rand.nextInt(10));
	NPC npc2 = new NPC(100 + ((laneWidth*2) + (laneWidth/2) - (56/2)), 0, 1 + rand.nextInt(10));
	NPC npc3 = new NPC(100 + ((laneWidth*3) + (laneWidth/2) - (56/2)), 0, 1 + rand.nextInt(10));
	NPC npc4 = new NPC(100 + ((laneWidth*0) + (laneWidth/2) - (56/2)), -1000, 1 + rand.nextInt(10));
	NPC npc5 = new NPC(100 + ((laneWidth*1) + (laneWidth/2) - (56/2)), -1000, 1 + rand.nextInt(10));
	NPC npc6 = new NPC(100 + ((laneWidth*2) + (laneWidth/2) - (56/2)), -1000, 1 + rand.nextInt(10));
	NPC npc7 = new NPC(100 + ((laneWidth*3) + (laneWidth/2) - (56/2)), -1000, 1 + rand.nextInt(10));
	NPC npc8 = new NPC(100 + ((laneWidth*0) + (laneWidth/2) - (56/2)), -5000, 1 + rand.nextInt(10));
	NPC npc9 = new NPC(100 + ((laneWidth*1) + (laneWidth/2) - (56/2)), -5000, 1 + rand.nextInt(10));
	NPC npc10 = new NPC(100 + ((laneWidth*2) + (laneWidth/2) - (56/2)), -5000, 1 + rand.nextInt(10));
	NPC npc11 = new NPC(100 + ((laneWidth*3) + (laneWidth/2) - (56/2)), -5000, 1 + rand.nextInt(10));
	NPC npc12 = new NPC(100 + ((laneWidth*0) + (laneWidth/2) - (56/2)), -10000, 1 + rand.nextInt(10));
	NPC npc13 = new NPC(100 + ((laneWidth*1) + (laneWidth/2) - (56/2)), -10000, 1 + rand.nextInt(10));
	NPC npc14 = new NPC(100 + ((laneWidth*2) + (laneWidth/2) - (56/2)), -10000, 1 + rand.nextInt(10));
	NPC npc15 = new NPC(100 + ((laneWidth*3) + (laneWidth/2) - (56/2)), -10000, 1 + rand.nextInt(10));
	NPC npc16 = new NPC(100 + ((laneWidth*0) + (laneWidth/2) - (56/2)), -12000, 1 + rand.nextInt(10));
	NPC npc17 = new NPC(100 + ((laneWidth*1) + (laneWidth/2) - (56/2)), -12000, 1 + rand.nextInt(10));
	NPC npc18 = new NPC(100 + ((laneWidth*2) + (laneWidth/2) - (56/2)), -12000, 1 + rand.nextInt(10));
	NPC npc19 = new NPC(100 + ((laneWidth*3) + (laneWidth/2) - (56/2)), -12000, 1 + rand.nextInt(10));
	NPC npc20 = new NPC(100 + ((laneWidth*0) + (laneWidth/2) - (56/2)), -15000, 1 + rand.nextInt(10));
	NPC npc21 = new NPC(100 + ((laneWidth*1) + (laneWidth/2) - (56/2)), -15000, 1 + rand.nextInt(10));
	NPC npc22 = new NPC(100 + ((laneWidth*2) + (laneWidth/2) - (56/2)), -15000, 1 + rand.nextInt(10));
	NPC npc23 = new NPC(100 + ((laneWidth*3) + (laneWidth/2) - (56/2)), -15000, 1 + rand.nextInt(10));
	
	Rect ltWall = new Rect(50, -100000, 50, 101000);
	Rect rtWall = new Rect(500, -100000, 50, 101000);
	Rect finish = new Rect(100, -100000, 400, 100);
	
	Explosion explosion = new Explosion((int)player.x, (int)(player.y - player.h / 2));
	
	double timer = 0;
	boolean playing;
	boolean won = false;
	
	Camera cam = new Camera(0, 0);
	
	Rect[] collidable;
	Rect[] gamePieces;
	NPC[] npc;
	
	@Override
	public void preLoop() {
		npc = new NPC[] {npc0,npc1, npc2, npc3, npc4, npc5, npc6, npc7, npc8, npc9, npc10, npc11, npc12, npc13, npc14, npc15, npc16, npc17, npc18, npc19, npc20, npc21, npc22, npc23};
		collidable = new Rect[]{npc0, npc1, npc2, npc3, npc4, npc5, npc6, npc7, npc8, npc9, npc10, npc12, npc13, npc14, npc15, npc16, npc17, npc18, npc19, npc20, npc21, npc22, npc23, npc11, ltWall, rtWall};
		gamePieces = new Rect[]{player, npc0, npc1, npc2, npc3, npc4, npc5, npc6, npc7, npc8, npc9, npc10, npc11, npc12, npc13, npc14, npc15, npc16, npc17, npc18, npc19, npc20, npc21, npc22, npc23};
		
		playing = true;
		explosion.load();
	}
	
	@Override
	public void inGameLoop() {
		// player
		player.move();
		player.applyUP();
		Camera.moveUp((int)player.vSpeed);
		// update screen
		if(playing) {
			timer += 0.16;
			
			player.speedUp();
			
			if(pressing[_A]) {
				player.applyLT();
				Camera.moveLeft(5);
			}
			if(pressing[_D]) {
				player.applyRT();
				Camera.moveRight(5);
			}
			if(pressing[SPACE]) {
				player.braking();
			}
			else {
				player.braking = false;
			}
			// computer
			for(NPC npc : npc) {
				npc.drive();
			}
			//collision
			for(Rect r : collidable) {
				if(player.overlaps(r)) {
					r.stop();
					player.stop();
					Camera.freeze(player);
					playing = false;
				}
			}
			if(player.overlaps(finish)) {
				won = true;
				for(Rect r : gamePieces) {
					r.stop();
				}
				playing = false;
			}
		}
		else if(!won){
			explosion.animate(4);
		}
		else {
			player.stop();
			Camera.freeze(player);
			playing = false;
		}
	}
	
	public void paint(Graphics g) {
		
		//b.draw(g);
		
		g.setColor(Color.red);
		
		for(NPC npc : npc) {
			npc.draw(g);
		}
		for(NPC npc : npc) {
			npc.drawHitBox(g);
		}
		
		player.draw(g);
		player.drawHitBox(g);
		
		g.setColor(Color.black);
		
		ltWall.draw(g);
		rtWall.draw(g);
		if (won) {
			g.setColor(Color.green);
			g.drawString("Stage Passed", 275, 200);
		}
		
		
		if (!playing && !won) {
			explosion.draw(g);
			g.setColor(Color.red);
			g.drawString("Stage Failed", 275, 200);
		}
		
		Camera.drawHud(g, player, timer);
		
	}

}
