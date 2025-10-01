/*
============================================================================
FILE : password.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION :  A GUI-based password authentication program that generates 
			   a randomized password based on a predefined PIN.
COPYRIGHT : October 22, 2024
REVISION HISTORY
Date: 				By: 				Description:
October 22, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

import java.util.Random;
import javax.swing.*;

public class password {
    private String pinValue;
    private int[] numArray;

    public password(String pin) {
        pinValue = pin;
        numArray = new int[10];
        randomizeNum();
    }

    public String getPin() {
        return pinValue;
    }

    public void setPin(String pin) {
        pinValue = pin;
    }

    private void randomizeNum() {
        Random rand = new Random();
        for (int i = 0; i < 10; i++) {
            numArray[i] = rand.nextInt(3) + 1;
        }
    }

    public int[] getNum() {
        return numArray;
    }

    public String displayAll() {
        StringBuilder numDisplay = new StringBuilder("PIN :   0 1 2 3 4 5 6 7 8 9\nNUM : ");
        for (int value : numArray) {
            numDisplay.append(value).append(" ");
        }
        return numDisplay.toString() + "\n\nEnter your randomized password:";
    }

    public boolean matchCheck(String userInput) {
        for (int i = 0; i < pinValue.length(); i++) {
            int pinDigit = Character.getNumericValue(pinValue.charAt(i));
            int expected = numArray[pinDigit];
            int entered = Character.getNumericValue(userInput.charAt(i));
            if (entered != expected) {
                return false;
            }
        }
        return true;
    }

    public void readInput() {
        String userInput;
        boolean validInput;

        do {
            String message = displayAll();
            userInput = JOptionPane.showInputDialog(null, message);

            if (userInput == null) {
                System.exit(0);
            }

            validInput = userInput.length() == pinValue.length();
            if (!validInput) {
                JOptionPane.showMessageDialog(null, "The password must be " + pinValue.length() + " digits long.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        } while (!validInput);

        boolean isCorrect = matchCheck(userInput);
        if (isCorrect) {
            JOptionPane.showMessageDialog(null, "Success! Providing access...");
        } else {
            JOptionPane.showMessageDialog(null, "Password is incorrect!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        password auth = new password("12345");
        auth.readInput();
    }
}
