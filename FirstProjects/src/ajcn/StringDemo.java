package ajcn;
import java.util.Scanner;
public class StringDemo{
	
	public static void main(String[] args) {
		
		String text = "Text processing is hard!";
		String number = "012345678901234567890123";
		System.out.println(text + "\n" + number);
		int i=text.indexOf("hard");
		System.out.println("The word \"hard\" starts at " + i);
		String textSubstring = text.substring(0,i);
		String textConcat = textSubstring + "easy!";
		String textUpper = textConcat.toUpperCase();
		System.out.println("The changed string is: \n" + textUpper + "\n\n");
		
		/*int n;
		String s1, s2;
		Scanner keyboard = new Scanner(System.in);
		
		n=keyboard.nextInt();
		s1=keyboard.nextLine();
		s2=keyboard.nextLine();
		
		System.out.println(n);
		System.out.println(s1);
		System.out.println(s2);*/
		
	}
}