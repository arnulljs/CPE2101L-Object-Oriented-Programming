/*
============================================================================
FILE : tictactoe.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Class file; This Java program is a simple Tic-Tac-Toe game with a graphical user interface 
			  that allows players to take turns, check for wins, 
			  and display the game
COPYRIGHT : October 22, 2024
REVISION HISTORY
Date: 				By: 				Description:
October 22, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;
import java.util.Scanner;
import javax.swing.*;
import java.awt.*;


public class tictactoe{
	
	private char[][] board;
	private int moves;
	private char player;
	private char winner;
	static Scanner k = new Scanner(System.in);
	
	public tictactoe() {
		board  = new char[3][3];
		player = 'X';
		winner = ' ';
		moves = 0;		
		restartGame();	
	}
	
	public void restartGame() {
		for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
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
	
	public void readInput() {
		JPanel panel = new JPanel(new BorderLayout());
        
        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                boardPanel.add(new JLabel(" " + board[i][j] + " ", SwingConstants.CENTER));
            }
        }
        panel.add(boardPanel, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        JTextField rowField = new JTextField(2);
        JTextField colField = new JTextField(2);
        inputPanel.add(new JLabel("Row (0-2): "));
        inputPanel.add(rowField);
        inputPanel.add(new JLabel("Column (0-2): "));
        inputPanel.add(colField);
        panel.add(inputPanel, BorderLayout.SOUTH);

        int result;
        do {
            result = JOptionPane.showConfirmDialog(null, panel, "Current Player: " + player, JOptionPane.OK_CANCEL_OPTION);
            
            if (result == JOptionPane.CANCEL_OPTION || result == JOptionPane.CLOSED_OPTION) {
                System.exit(0);
            }
            
            if (result == JOptionPane.OK_OPTION) {
                try {
                    int row = Integer.parseInt(rowField.getText());
                    int col = Integer.parseInt(colField.getText());
                    if (addMove(row, col)) break;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Please enter valid numbers.");
                }
                JOptionPane.showMessageDialog(null, "Invalid move. Try again.");
            }
        } while (result == JOptionPane.OK_OPTION);
    }
	
	public void displayBoard() {
		StringBuilder boardDisplay = new StringBuilder("Board:\n");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                boardDisplay.append(board[i][j]).append(" ");
            }
            boardDisplay.append("\n");
        }
        JOptionPane.showMessageDialog(null, boardDisplay.toString(), "Tic Tac Toe Board", JOptionPane.PLAIN_MESSAGE);
	}
	
	public boolean addMove(int row, int col) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-') {
            board[row][col] = player;
            moves++;
            return true;
        }
        JOptionPane.showMessageDialog(null, "Invalid input. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
		return false;
	}
	
	public boolean winnerCheck() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                winner = player;
                return true;
            }
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                winner = player;
                return true;
            }
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            winner = player;
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            winner = player;
            return true;
        }
        return false;		
	}
	
	public boolean drawCheck() {
	        return moves == 9 && winner == ' ';
	    }
	
    public void switchPlayer() {
        if (player == 'X') {
        	player='O';
        }else {
        	player='X';
        }
    }
}