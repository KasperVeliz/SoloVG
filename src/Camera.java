import java.awt.Font;
import java.awt.Graphics;
import java.text.*;

public class Camera {
	static double x;
	static double y;
	
	static Font tFont = new Font("Monospaced", Font.BOLD, 30);
	static Font cFont = new Font("Monospaced", Font.PLAIN, 20);
	
	public Camera(double x, double y) {
		this.x = x;
		this.y = y;
	}
	
	public static void moveLeft(double dx) {
		x -= dx;
	}
	
	public static void moveRight(double dx) {
		x += dx;
	}
	
	public static void moveUp(double dy) {
		y -= dy;
	}
	public static void freeze(Racer r) {
		y = r.y - (750);
	}
	
	public static void drawHud(Graphics g, Racer racer, double timer) {
		g.setFont(tFont);
		g.drawString("Current Speed: " + (int)racer.vSpeed, 0, 50);
		//g.drawString("Player y: " + (int)racer.y, 0, 50);
		g.drawString("Time: " + new DecimalFormat("000.000").format(timer), 350, 50);
		g.setFont(cFont);
		g.drawString("Brakes: Spacebar", 0, 100);
	}
}
