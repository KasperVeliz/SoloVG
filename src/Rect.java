import java.awt.*;

public class Rect {
	double x;
	double y;
	
	double w;
	double h;
	
	double vSpeed;
	double hSpeed;
	double vx;
	double vy;
	
	public Rect(int x, int y, int w, int h) {
		this.x = x;
		this.y = y;
		this.w = w;
		this.h = h;
		vSpeed = 0;
		hSpeed = 0;
	}
	
	public boolean overlaps(Rect r) {
			return(	(x <= r.x + r.w) &&
					(y <= r.y + r.h) &&
					(x + w >= r.x) &&
					(y + h >= r.y));
	}
	
	public void draw(Graphics g) {
		g.drawRect((int)(x-Camera.x), (int)(y-Camera.y), (int)w, (int)h);
	}
	
	public void drawHitBox(Graphics g) {
		g.drawRect((int)(x - Camera.x), (int)(y - Camera.y), (int)w, (int)h);
	}
	
	public void setHandling(double speed) {
		hSpeed = speed;
	}
	
	public void setSpeed(double speed) {
		vSpeed = speed;
	}
	
	public void move() {
		x += vx;
		y += vy;
		vx = 0;
		vy = 0;
	}
	
	public void applyRT() {
		vx = hSpeed;
	}
	
	public void applyLT() {
		vx = -hSpeed;
	}
	
	public void applyUP() {
		vy = -vSpeed;
	}
	
	public void applyDN() {
		vy = vSpeed;
	}
	
	public void stop() {
		vSpeed = 0;
		hSpeed = 0;
	}
}
