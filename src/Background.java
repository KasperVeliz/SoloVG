import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;

public class Background {
	Image background = Toolkit.getDefaultToolkit().getImage("images/road.png");
	
	private int screenHeight = 1000;
	private int tileHeight = 112;
	private int rows = screenHeight / tileHeight + 4;
	private int x;
	private int w;
	
	public Background(int x, int w) {
		this.x = x;
		this.w = w;
	}
	
	public void draw(Graphics g) {
		for(int i = 0; i < rows; i++) {
			g.drawImage(background, x, 1000 - (i * tileHeight), w, tileHeight, null);
		}
	}
}
