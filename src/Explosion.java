import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

public class Explosion {
	BufferedImage explosion;
	int currentFrame = 0;
	int frameDurration = 5;
	int durration = 5;
	int x;
	int y;
	
	public Explosion(int x, int y) {
		this.x = x;
		this.y = y;
		load();
	}
	
	public void load() {
		try {
			explosion = ImageIO.read(new File("images/explosion.png"));
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void animate(int delay) {
		frameDurration++;
		
		if (frameDurration > delay) {
			if (currentFrame < durration) {
				currentFrame++;
			}
			else {
				currentFrame = 0;
			}
			frameDurration = 0;
		}
	}
	
	public Image getSprite() {
		/*	Generate sprite from:
		 * 	BufferedImage(currentSheet)
		 * 	spriteH = 128
		 * 	spriteW = 128
		 * 	row = direction
		 * 	col = currentFrame
		 */
		
		return explosion.getSubimage(currentFrame * 32, 0, 32, 32);
	}
	
	public void draw(Graphics g) {
		g.drawImage(getSprite(), x, y, 100, 100, null);
	}
}
