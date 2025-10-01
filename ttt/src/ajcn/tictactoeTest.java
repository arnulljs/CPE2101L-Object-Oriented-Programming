/*
============================================================================
FILE : tictactoeTest.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Main file; This Java program is a simple Tic-Tac-Toe game with a graphical user interface 
			  that allows players to take turns, check for wins, 
			  and display the game
COPYRIGHT : October 22, 2024
REVISION HISTORY
Date: 				By: 				Description:
October 22, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;
import javax.swing.*;
import java.awt.*;

public class tictactoeTest{
public static void main(String[] args) {
    tictactoe game = new tictactoe();

    while (!game.drawCheck() && game.getWinner() == ' ') {
        game.displayBoard();
        game.readInput();

        if (game.winnerCheck()) {
            game.displayBoard();
            JOptionPane.showMessageDialog(null, "The player: " + game.getPlayer() + " is the winner!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
            break;
        }

        game.switchPlayer();
    }

    if (game.drawCheck()) {
    	 JOptionPane.showMessageDialog(null, "The game ends in a draw!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
    }
}
}