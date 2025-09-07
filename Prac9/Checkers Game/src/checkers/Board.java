package checkers;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import static java.lang.Math.*;

public class Board extends JPanel implements MouseListener {
	private static final int numRowCol = 8;
	private Square[][] squares = new Square[numRowCol][numRowCol];
	private Square firstSelected = null;
	private Square secondSelected = null;
	private boolean isBlackTurn = true;

	public Board() {
		// TODO create squares and add pieces to each square to match the default
		// configuration of the
		// board from the image   
		for(int row = 0 ; row < numRowCol ; row++) {
			for(int col = 0 ; col < numRowCol ; col++) {
				boolean isDark = (row + col) % 2 == 0;
				squares[row][col] = new Square(row , col , isDark);

				 if (row < 3 && isDark) { 
	                    squares[row][col].addPiece(new Piece(Piece.BLACK));
	             } else if (row > 4 && isDark) { 
	                    squares[row][col].addPiece(new Piece(Piece.RED));
	             }
			}
		}
		repaint();
		
		this.addMouseListener(this);
		setPreferredSize(new Dimension(Square.SIZE * numRowCol, Square.SIZE * numRowCol));
	}

	public void paintComponent(Graphics g) {
		// TODO draw each square
		super.paintComponent(g);
		for(int row = 0 ; row < numRowCol ; row++) {
			for(int col = 0 ; col < numRowCol ; col++) {
				squares[row][col].draw(g);
				if (squares[row][col].getPiece() != null) {
	                Piece piece = squares[row][col].getPiece();
	                piece.draw(g, squares[row][col].getX(), squares[row][col].getY(), Square.SIZE, Square.SIZE);
	            }
			}
		}
		
	}

	// TODO Select the first Square and then select the second square. Execute the
	// move IF IT IS VALID
	@Override
	public void mouseClicked(MouseEvent e) {
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		int row = e.getY() / Square.SIZE;
		int col = e.getX() / Square.SIZE;

		if(row < 0 || row >= 8 || col < 0 || col >= 8)return;
		
		Square clicked = squares[row][col];
		
		if(firstSelected == null) {
			
			if((clicked.getPiece() != null && clicked.getPiece().getColor() == Piece.BLACK) == isBlackTurn) {
				firstSelected = clicked;
			}
		}else {
			secondSelected = clicked;
			move();
			capture();
			checkWin();
			firstSelected = null;
			secondSelected = null;
			repaint();
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		//System.out.println("Mouse Released");
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		//System.out.println("Mouse Entered");
	}

	@Override
	public void mouseExited(MouseEvent e) {
		//System.out.println("Mouse Exited");
	}

	public void capture() {
		// TODO execute capture 
		// Hint: to reuse code, you can call move within this method
		//move();
		Piece piece = firstSelected.getPiece();
	    if (piece == null) return;
		int startRow = firstSelected.getY() / Square.SIZE;
	    int startCol = firstSelected.getX() / Square.SIZE;
	    int endRow = secondSelected.getY() / Square.SIZE;
	    int endCol = secondSelected.getX() / Square.SIZE;

	    int rowDiff = endRow - startRow;
	    int colDiff = endCol - startCol;

	    if (Math.abs(rowDiff) == 1 && Math.abs(colDiff) == 1) {
	    	move();
	    	
	    }else if (Math.abs(rowDiff) == 2 && Math.abs(colDiff) == 2) {
	    	int midRow = (startRow + endRow) / 2;
	 	    int midCol = (startCol + endCol) / 2;
	 	    Square middle = squares[midRow][midCol];
	 	   if((middle.getPiece() != null && middle.getPiece().getColor() == Piece.BLACK) != (piece.getColor() == Piece.BLACK)) {
	 	    	 if ((piece.getColor() == Piece.BLACK && rowDiff == 2) || 
	 		        (piece.getColor() == Piece.RED && rowDiff == -2)) {

	 	    		 secondSelected.addPiece(piece);
	 	    		 firstSelected.removePiece();
	 	    		 middle.removePiece();
	 	    		 isBlackTurn = !isBlackTurn;
//	 	    		 int scoreBlack = 0;
//	 	    		 int scoreRed = 0;
//	 	    		 if(isBlackTurn) {
//	 	    			 scoreBlack++;
//	 	    		 }else {
//	 	    			 scoreRed++;
//	 	    		 }
//	 	    		 System.out.println("PLAYERS SCORE : ");
//	 	    		 System.out.println("BLACK PLAYER : " + scoreRed);
//	 	    		 System.out.println("RED PLAYER : " + scoreBlack);
//	 	    		 if(scoreBlack > scoreRed) {
//		 	    		 System.out.println("RED PLAYER WIN");
//	 	    		 }else if(scoreRed > scoreBlack) {
//		 	    		 System.out.println("BLACK PLAYER WIN");
//	 	    		 }
	 	    	 }
	 	    }
	    }
	}

	public void move() {
		// TODO execute move
		 if (firstSelected == null || secondSelected == null) return;

		 Piece piece = firstSelected.getPiece();
		 if (piece == null) return;

		 int startRow = firstSelected.getY() / Square.SIZE;
		 int startCol = firstSelected.getX() / Square.SIZE;
		 int endRow = secondSelected.getY() / Square.SIZE;
		 int endCol = secondSelected.getX() / Square.SIZE;

		 int rowDiff = endRow - startRow;
		 int colDiff = endCol - startCol;

		 if (!secondSelected.getIsDark() || secondSelected.getPiece() != null) return;

		 if (Math.abs(rowDiff) == 1 && Math.abs(colDiff) == 1) {

		     if ((piece.getColor() == Piece.BLACK && rowDiff == 1) || 
		        (piece.getColor() == Piece.RED && rowDiff == -1)) {

		         secondSelected.addPiece(piece);
		         firstSelected.removePiece();
		         isBlackTurn = !isBlackTurn;
		     }
		 }
	}
	
	public void checkWin() {
		// TODO check if one of the players has won the game after a move is executed
		Piece piece = secondSelected.getPiece();
	    if (piece == null) return;
	    
	    int endRow = secondSelected.getY() / Square.SIZE;
	   
		if(piece.getColor() == Piece.BLACK && endRow == 7) {
			if(!piece.isCrown()) {
				piece.makeCrown();
			}
		}else if(piece.getColor() == Piece.RED && endRow == 0) {
			if(!piece.isCrown()) {
				piece.makeCrown();
			}
		}
		
	}

}
