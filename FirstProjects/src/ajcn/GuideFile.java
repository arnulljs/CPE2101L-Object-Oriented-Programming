/*
============================================================================
FILE : GuideFile.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Guide file
COPYRIGHT : September 11, 2024
REVISION HISTORY
Date: 					By: 				Description:
August 28, 2024 		Arnold Najera 		Creation and testing
September 1, 2024 		Arnold Najera		Finalization, addition of comments
============================================================================
*/
package ajcn;
import java.util.Scanner;
public class GuideFile{
	
	public static final int QUARTER = 25; //Static data type 
	
	/*
	============================================================================
	FUNCTION : main
	DESCRIPTION : main function containing bulk of the code
	ARGUMENTS : String[] args
	String args[] - arguments or parameters passed as an array
	===========================================================================
	*/
	public static void main(String[] args) {
	
		Scanner keyboard = new Scanner(System.in); //User input keyboard
		keyboard.close(); //Close keyboard
		StringBuilder build = new StringBuilder("Java"); //String builder with more functions
		int decimal=0;
		
		String s="Java";
		
		//String functions
		char c=s.charAt(2); //Returns char at index in string. Starts at 0
		//c='v'
		int i=s.compareTo("C++"); //Compare if this string comes first alphabetically. 1 if yes, 0 if no
		//i is 1
		String s2 = s.concat("rocks"); //Returns new string with string concatenated 
		//s2="Javarocks"
		boolean b = s.equalsIgnoreCase("Java"); //Returns if string is equal ignoring case
		//b=true
		boolean b = s.equals("Java"); //Returns if string is equal checking case
		//b=true
		int i=s.indexOf("va"); //Returns index of first occurrence of substring. -1 if not found
		//i=2
		int i=s.lastIndexOf("a"); //Returns index of last occurrence of substring
		//i=3
		int i=s.length(); //Returns length of string
		//i=4
		String s2=s.toLowerCase(); //Returns lowercased version
		//s2="java"
		String s2=s.toUpperCase(); //Returns uppercased version
		//s2="JAVA"
		String s2=s.replace("a","o"); //Replaces characters in parameter 1 with parameter 2
		//s2="Jovo"
		String s2=s.substring(2); //Returns new string with same characters as substring starting at index
		//s2="va"
		String s2=s.substring(1,3); //Returns new string with character as substring, not including parameter 2
		//s2="av"
		String s2=s.trim(); //Returns new string without whitespace
		//s2="        Java           "
		//s2="Java"
		build.append("poop"); //Append at the end of the string
		//build="Javapoop"
		build.insert(1,"poop"); //Insert parameter 2 at index in parameter 1
		//build="Jpoopava"
		build.replace(1,3,"poop"); //Replaces string from parameter 3 from index start in parameter 1 to 2
		//build="Jpoopa"
		build.reverse(); //Reverses string
		//build="avaJ"
		build.delete(1,3); //Deletes string
		//build="Ja"
		build.capacity(); //Returns current capacity of StringBuilder. The capacity is the amount of storage available for newly inserted characters, beyond which an allocation will occur. 
		
		//Loop for input and validation
			do {
				System.out.println("Enter decimal: (1-31) ");
				while(!keyboard.hasNextInt()) {
					System.out.println("Invalid input!");
					keyboard.next();
				}
				decimal=keyboard.nextInt();
			}while(decimal < 1 || decimal > 31);
				
		decimal=keyboard.nextBoolean();
		decimal=keyboard.nextByte();
		decimal=keyboard.nextDouble();
		decimal=keyboard.nextFloat();
		decimal=keyboard.nextInt();
		decimal=keyboard.nextLine();
		decimal=keyboard.nextLong();
		decimal=keyboard.nextShort();
		
		//Math functions
		Math.max(5, 10); //Max number between 2 parameters
		Math.min(5, 10); //Minimum number between 2 parameters 
		Math.sqrt(64); //Square root
		Math.cbrt(64); //Cube root
		Math.abs(-4.7); //Absolute value
		Math.random(); //Random value between 0 and 1
		Math.pow(5, 10); //Power. Parameter 1 is base, parameter 2 is exponent
		Math.round(6.789); //Rounds to nearest value
		Math.ceil(3.4); //Ceiling function
		Math.floor(3.4); //Floor function 
		Math.signum(-4.7); //Returns sign
		Math.log(decimal); //Natural log
		Math.exp(decimal); //E raised to power of value.
		Math.sin(decimal); //Sine
		Math.cos(decimal); //Cosine
		Math.tan(decimal); //Tangent 
		Math.asin(decimal); //Arc Sine
		Math.acos(decimal); //Arc Cosine
		Math.atan(decimal); //Arc Tangent
		Math.sinh(decimal); //Hyperbolic Sine
		Math.cosh(decimal); //Hyperbolic Cosine
		Math.tanh(decimal); //Hyperbolic Tangent 
		Math.toDegrees(decimal); //Converts to degrees 
		Math.toRadians(decimal); //Converts to radians
	}
	
	
	
}