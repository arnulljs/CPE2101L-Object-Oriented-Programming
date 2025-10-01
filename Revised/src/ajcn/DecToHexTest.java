/*
============================================================================
FILE : LE2_3.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Program that converts decimal to hexadecimal.
COPYRIGHT : September 4, 2024
REVISION HISTORY
Date: 						By: 					Description:
September 4, 2024			Arnold Najera			Creation and comments
============================================================================
*/
package ajcn;
public class DecToHexTest{
	
	/*
	============================================================================
	FUNCTION : main
	DESCRIPTION : Contains bulk of the code
	ARGUMENTS : String[] args
	String[] args - parameter and arguments passed through main as string array
	===========================================================================
	*/
	
	public static void main(String[] args) {
		//Variable declaration and input
		DecToHex convert = new DecToHex();
		int decimal=0;
		
		System.out.print("Enter a decimal number: ");
		decimal=convert.readInput();
		convert.setDecimal(decimal);
		System.out.print("Hexadecimal Number: ");
		convert.conversion();
	}
	}