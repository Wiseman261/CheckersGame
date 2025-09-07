package checkers;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;

import javax.swing.*;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import java.awt.Image;
public class Piece {

	public static final int BLACK = 0;
	public static final int RED = 1;

	private int color;
	private Image image = null;
	private boolean isCrown = false;

	public Piece(int color) {
		// TODO display image of correct piece in the square
		this.color = color;
		 if (color == BLACK) {
	            image = new ImageIcon("images/black.gif").getImage();
	        } else if (color == RED) {
	            image = new ImageIcon("images/red.gif").getImage();
	        }

	        if (image == null) {
	            System.out.println("Failed to load image for color: " + (color == BLACK ? "BLACK" : "RED"));
	        }
	}	

	public int getColor() {
		return color;
	}
	
	public boolean isCrown() {
		return isCrown;
	}

	public void draw(Graphics g, int x, int y, int height, int width) {
		// TODO draw the image in the square
		  if (image != null) {
	            g.drawImage(image, x, y,height,width, null);  
	        } else {
	            System.out.println("Image is null, cannot draw.");
	        }
	}
	
	public void makeCrown() {
		// TODO display image of the correct king piece in the square
		isCrown = true;
		System.out.println("crown " + isCrown);
		if(color == BLACK) {
			image = (new ImageIcon("images/blackcrown.gif")).getImage();
			System.out.println("crown black");
		}
		else if(color == RED) {
			image = (new ImageIcon("images/redcrown.png")).getImage();
			System.out.println("crown red");
		}
	}
}
