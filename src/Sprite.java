
public class Sprite extends Rect{
	String name;
	
	public Sprite(String name, int x, int y, int w, int h, double s, double handling) {
		super(x, y, w, h);
		// TODO Auto-generated constructor stub
		this.name = name;
		setSpeed(s);
		setHandling(handling);
	}
}
