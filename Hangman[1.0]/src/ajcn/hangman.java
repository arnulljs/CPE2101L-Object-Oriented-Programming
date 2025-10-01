/*
============================================================================
FILE : hangman.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION :  Hangman game that lets players guess letters of a random word 
			   using a GUI with JOptionPane, tracking incorrect guesses 
			   until they win or exit.
COPYRIGHT : October 22, 2024
REVISION HISTORY
Date: 				By: 				Description:
October 22, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class hangman {
    
    private static String[] words = {
        "computer", "code", "engineering", "industrial", "civil", 
        "chemical", "electrical", "electronics", "mechanical", 
        "architecture", "arts", "algebra", "calculus", "trigonometry", "geometry"
    };
    
    private int missCount;
    private char[] wordChosen;
    private char[] hiddenWord;

    public hangman() {
        Random random = new Random();
        wordChosen = words[random.nextInt(words.length)].toCharArray();
        hiddenWord = new char[wordChosen.length];
        hideWord(hiddenWord);
        missCount = 0;
    }

    public static void hideWord(char[] listInput) {
        for (int i = 0; i < listInput.length; i++) {
            listInput[i] = '*';
        }
    }

    public boolean matchCheck(char guessInput) {
        boolean match = false;
        for (int i = 0; i < wordChosen.length; i++) {
            if (wordChosen[i] == guessInput) {
                match = true;
                hiddenWord[i] = guessInput;
            }
        }
        return match;
    }

    public boolean isComplete() {
        for (char e : hiddenWord) {
            if (e == '*') return false;
        }
        return true;
    }

    public void printStatus() {
        StringBuilder status = new StringBuilder();
        status.append("Chosen word: ").append(hiddenWord).append("\n");
        status.append("You missed ").append(missCount).append(" time/s");
        JOptionPane.showMessageDialog(null, status.toString(), "Game Status", JOptionPane.INFORMATION_MESSAGE);
    }

    public char getGuess() {
        String input = JOptionPane.showInputDialog(null, "Enter a letter in word: " + new String(hiddenWord));
        return input != null && !input.isEmpty() ? input.charAt(0) : '\0';
    }

    public void play() {
        String playAgain;
        do {
            while (!isComplete()) {
                char guess = getGuess();
                if (guess == '\0') {
                    return;
                }
                if (!matchCheck(guess)) {
                    missCount++;
                    JOptionPane.showMessageDialog(null, guess + " is not in the word.", "Wrong Guess", JOptionPane.ERROR_MESSAGE);
                }
            }
            printStatus();
            playAgain = JOptionPane.showInputDialog("Do you want to guess another word? Enter y or n");
        } while (playAgain != null && playAgain.charAt(0) == 'y');
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            hangman game = new hangman();
            game.play();
        });
    }
}
