package ajcn;
import java.util.Scanner;

public class hangman{
	
	private static final String[] words;
	private int missCount;
	private String wordChosen;
	
	public static char[] getWord() {
		String[] words = {"computer", "code", "engineering", "industrial", "civil", "chemical", 
								"electrical", "electronics", "mechanical", "architecture", "arts", 
								"algebra", "calculus", "trigonometry", "geometry"};

		String pick = words[(int)(Math.random() * words.length)];
		char[] word = new char[pick.length()];

		for (int i = 0; i < word.length; i++) {
			word[i] = pick.charAt(i);
		}
		return word;
	}
	
	public static void hideWord(char[] listInput) {
		for (int i = 0; i < listInput.length; i++) {
			listInput[i] = '*';
		}
	}
	
	public static boolean matchCheck(char[] wordInput, char[] emptyInput, char guessInput) {
		boolean match = false;
		int message = 2;
		for (int i = 0; i < wordInput.length; i++) {
			if (wordInput[i] == guessInput) {
				match = true;
				if (emptyInput[i] == guessInput)
					message = 1;
				else { 
					emptyInput[i] = guessInput; // the actual letter is then displayed.
					message = 0;
				}
			}
		}
		if (message > 0)
			print(message, guessInput);
		return match;
	}
	
	public static boolean isComplete(char[] emptyInput) {
		for (char e: emptyInput) {
			if (e == '*')
				return false;
		}
		return true;
	}
	
	public static void print(char[] wordInput, int missInput) {
		System.out.print("Chosen word: ");
		System.out.print(wordInput);
		System.out.println(" You missed " + missInput + " time/s");
	}

	public static void print(int x, char guessInput) {
		System.out.print("\t" + guessInput);
		switch (x) {
			case 1 : System.out.println(" is already in the word"); break;
			case 2 : System.out.println(" is not in the word");
		}
	}

	public static char getGuess(char[] fill){
		Scanner input = new Scanner(System.in);
		System.out.print("(Guess) Enter a letter in word ");
		System.out.print(fill);
		System.out.print(" > ");
		String g = input.next();
		return g.charAt(0);
	}
		
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		String play;
		do {
			
			char[] word = getWord();
			
			char[] asterisks = new char[word.length];
			hideWord(asterisks);

			int missed = 0;
			do {
				char guess = getGuess(asterisks);		
				
				if (!matchCheck(word, asterisks, guess))
					missed++;
					
			} while (!isComplete(asterisks));
			
			print(word, missed);
			
			System.out.println("Do you want to guess another word? Enter y or n>");
			play = input.next();

		} while (play.charAt(0) == 'y');
		input.close();
	}
}