package ajcn;
import java.util.Scanner;

public class DecToHex{
	
	private int decimal;
	Scanner keyboard = new Scanner(System.in);
	StringBuilder hex= new StringBuilder();
	
	public int readInput() {
		int count = -1;
		while(count<0) {
			while(!keyboard.hasNextInt()) {
				System.out.println("Invalid input! Must be a valid integer");
				keyboard.next();
			}
			count=keyboard.nextInt();
			if(count<0) {
				System.out.println("Invalid input! Please stay within the range!");
			}	
		}
		return count;
	}
	
	public void setDecimal(int decimalInput){
		decimal=decimalInput;
	}
	public int getDecimal(){
		return decimal;
	}
	
	public void conversion() {
		int remainder;
		
		while(decimal!=0) {
			remainder = decimal%16;
			decimal/=16;
			hexAppend(remainder);
		}
		reverseHex();
		System.out.println(hex);
	}
	
	private void hexAppend(int remainder) {
		switch(remainder) {
		case 0:
			hex.append("0");
			break;
		case 1:
			hex.append("1");
			break;
		case 2:
			hex.append("2");
			break;
		case 3:
			hex.append("3");
			break;
		case 4:
			hex.append("4");
			break;
		case 5:
			hex.append("5");
			break;
		case 6:
			hex.append("6");
			break;
		case 7:
			hex.append("7");
			break;	
		case 8:
			hex.append("8");
			break;
		case 9:
			hex.append("9");
			break;
		case 10:
			hex.append("A");
			break;
		case 11:
			hex.append("B");
			break;
		case 12:
			hex.append("C");
			break;
		case 13:
			hex.append("D");
			break;
		case 14:
			hex.append("E");
			break;
		case 15:
			hex.append("F");
			break;
	}	
	}
	
	private void reverseHex() {
		hex.reverse();
	}
}