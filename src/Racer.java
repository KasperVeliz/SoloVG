import java.awt.*;


public class Racer extends Sprite{
	enum State{
		DRIVING("images/gr86.png"),
		BRAKING("images/gr86_Brake.png");
		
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
	
	public Racer(int x, int y, double s, double handling) {
		super("gr86", x, y, 56, 112, s, handling);
		// TODO Auto-generated constructor stub
		setState(State.DRIVING);
	}
	
	public void setState(State s) {
		state = s;
	}

	public void speedUp() {
		if(vSpeed < 100) {
			setSpeed(vSpeed + .2);
		}
		else if(vSpeed < 150) {
			setSpeed(vSpeed + 0.15);
		}
		else if(vSpeed < 200) {
			setSpeed(vSpeed + 0.1);
		}
		else {
			vSpeed = 200;
		}
	}
	
	public void braking() {
		setState(State.BRAKING);
		braking = true;
		if(vSpeed > 0) {
			vSpeed -= .9;
		}
		else if(vSpeed > 100) {
			vSpeed -= .7;
		}
		else if(vSpeed > 150) {
			vSpeed -= .5;
		}
		else {
			stop();
		}
	}
	
	@Override
	public void draw(Graphics g) {
		if(!braking) {
			setState(State.DRIVING);
		}
		g.drawImage(state.getSprite(), (int)(x - Camera.x), (int)(y - Camera.y), (int)w, (int)h, null);
	}
}
