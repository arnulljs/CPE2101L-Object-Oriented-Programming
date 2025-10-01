package ajcn;
import java.util.Random;
import java.util.Scanner;

public class password {
    private String pin;
    private int[] num;

    public password(String pin) {
        this.pin = pin;
        this.num = new int[10];
        randomizeNum();
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    private void randomizeNum() {
        Random rand = new Random();
        for (int i = 0; i < 10; i++) {
            num[i] = rand.nextInt(3) + 1;
        }
    }

    public int[] getNum() {
        return num;
    }

    public String displayAll() {
        String pinDisplay = "PIN : 0 1 2 3 4 5 6 7 8 9";
        StringBuilder numDisplay = new StringBuilder("NUM : ");
        for (int i = 0; i < 10; i++) {
            numDisplay.append(num[i]).append(" ");
        }
        return pinDisplay + "\n" + numDisplay.toString() + "\n\nEnter your randomized password:";
    }

    public boolean matchCheck(String userInput) {
        for (int i = 0; i < pin.length(); i++) {
            int pinDigit = Character.getNumericValue(pin.charAt(i));
            int expected = num[pinDigit];
            int entered = Character.getNumericValue(userInput.charAt(i));
            if (entered != expected) {
                return false;
            }
        }
        return true;
    }

    public void readInput() {
        Scanner scanner = new Scanner(System.in);
        String userInput = null;
        boolean validInput = false;

        while (!validInput) {
            System.out.println(displayAll());
            userInput = scanner.nextLine();

            if (userInput.length() != pin.length()) {
                System.out.println("The password is too short! Please input a " + pin.length() + "-digit password.");
            } else {
                validInput = true;
            }
        }

        boolean isCorrect = matchCheck(userInput);
        if (isCorrect) {
            System.out.println("Success! Providing access...");
        } else {
            System.out.println("Password is incorrect!");
        }

        scanner.close();
    }

    public static void main(String[] args) {
        password auth = new password("12345");
        auth.readInput();
    }
}
