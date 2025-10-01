import java.util.Scanner;
import javax.swing.*;

public class tictactoe{
	private char[][] board;
	private int moves;
	private char player;
	private char winner;
	
	public tictactoe() {
		board = new char[3][3];
		moves = 0;
		player = 'X';
		winner = ' ';
		restartGame();
	}
	
	public void restartGame() {
		for (int i = 0; i<3; i++) {
			for (int j = 0; j<3; j++) {
				board[i][j] = ' ';
			}
		}
		player = 'X';
		winner = ' ';
		moves = 0;
	}
	
	public char getPlayer() {
		return player;
	}
	
	public char getWinner() {
		return winner;
	}
	
	public void displayBoard() {
		StringBuilder gameBoard = new StringBuilder();
		for (int i = 0; i<3; i++) {
			for (int j = 0; j<3; j++) {
				gameBoard.append(board[i][j]).append(" ");
		
			}
			gameBoard.append("\n");
		}
		
		String display = "Game Board: " + gameBoard;
		readInput(display);	
	}
	
	public void readInput(String display) {
		while(winner==' ') {
		String input = JOptionPane.showInputDialog(display + "\nEnter your move in rows and columns (ex. 1 3)");
		if (input == null || input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter again.");
            continue;
        }

        String[] parts = input.split(" ");
        if (parts.length != 2) {
            JOptionPane.showMessageDialog(null, "Please enter row and column numbers.");
            continue;
        }
		}
	}
	
}