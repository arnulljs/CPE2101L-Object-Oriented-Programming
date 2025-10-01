/*
============================================================================
FILE : LE2_2.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Program that flips coin heads or tails
COPYRIGHT : September 4, 2024
REVISION HISTORY
Date: 						By: 					Description:
September 4, 2024			Arnold Najera			Creation and comments
============================================================================
*/
package ajcn;

public class HeadsOrTailsTest{
	
	/*
	============================================================================
	FUNCTION : main
	DESCRIPTION : Contains bulk of the code
	ARGUMENTS : String[] args
	String[] args - parameter and arguments passed through main as string array
	===========================================================================
	*/
	
	public static void main(String[] args) {
		
		HeadsOrTails flip = new HeadsOrTails();
		//UI print
		System.out.println("============= SIMULATION =============");
		System.out.println("             𝓗𝓮𝓪𝓭𝓼 𝓸𝓻 𝓣𝓪𝓲𝓵𝓼\nResults:");
		flip.coinFlip();
	
	}
	}