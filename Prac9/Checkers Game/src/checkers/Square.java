package checkers;

import java.awt.*;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Square {
	
	public static final int SIZE = 60;
	private Piece p = null;
	private int x, y;
	private boolean isDark;
	
	public Square(int row, int col,boolean isDark) {
		x = col * SIZE;
		y = row * SIZE;
		this.isDark = isDark;
	}
	
	public int getX() {
		return x;
	}
	
	public int getY() {
		return y;
	}
	public boolean getIsDark() {
		return isDark;
	}

	public Piece getPiece() {
		return p;
	}

	public void addPiece(Piece p){
		this.p = p;
	}
	
	public void removePiece(){
		p = null;
	}

	public void draw(Graphics g) {
		if(isDark) {
			g.setColor(Color.GRAY);
		}else {
			g.setColor(Color.WHITE);
		}
		g.fillRect(getX(), getY(), SIZE, SIZE);
		
		if(p != null) {
			p.draw(g,getX(), getY(), SIZE, SIZE);
		}
	}	
}
