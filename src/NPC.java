import java.awt.Graphics;
import java.util.Random;
import java.awt.Image;
import java.awt.Toolkit;


public class NPC extends Sprite{
	enum State{
		DRIVING("images/npc_gr86.png"),
		BRAKING("images/npc_gr86_Brake.png");
		
		private final String filename;
		
		State(String filename){
			this.filename = filename;
		}
		
		public String getFileName() {
			return filename;
		}
		
		public Image getSprite() {
			return Toolkit.getDefaultToolkit().getImage(getFileName());
		}
	}
	
	State state;
	
	public boolean braking = false;
	
	Random rand = new Random();
	
	//private int brakeChance = 50;
	//private int accelerateChance = 7;
	private int maxSpeed = 80 + rand.nextInt(20);
	
	
	
	public NPC(int x, int y, double s) {
		super("gr86", x, y, 56, 112, s, 0);
		// TODO Auto-generated constructor stub
		setState(State.DRIVING);
	}
	
	public void setState(State s) {
		state = s;
	}
	
	public void speedUp() {
		if(vSpeed < maxSpeed / 2) {
			setSpeed(vSpeed + .2);
		}
		else if(vSpeed < maxSpeed) {
			setSpeed(vSpeed + 0.1);
		}
		else {
			vSpeed = maxSpeed;
		}
	}

	public void drive() {
		speedUp();
		applyUP();
		move();
	}
	
//	public void braking() {
//		setState(State.BRAKING);
//		braking = true;
//		if(vSpeed < maxSpeed) {
//			vSpeed -= .5;
//		}
//		else if(vSpeed >= maxSpeed) {
//			vSpeed -= .35;
//		}
//		else {
//			speedUp();
//		}
//	}
	
	@Override
	public void draw(Graphics g) {
		if(!braking) {
			setState(State.DRIVING);
		}
		g.drawImage(state.getSprite(), (int)(x - Camera.x), (int)(y - Camera.y), (int)w, (int)h, null);
	}
}
