import java.util.Scanner;

public class FruitJuiceTest{	
	
	static Scanner k = new Scanner(System.in);
	private static Dispenser apple;
	private static Dispenser orange;
	private static Dispenser mango;
	private static Dispenser punch;
	private static CashRegister register;

	public static void main(String[] args) {
		
		register = new CashRegister(500.00);
		apple = new Dispenser(50, 50.00);
		orange = new Dispenser(50, 60.00);
		mango = new Dispenser(50, 55.00);
		punch = new Dispenser(50, 75.00);
		
		showStock();
	}
	
	public static void showStock() {
		String menuChoice;
		System.out.println("\t====Juice Machine=====");
		System.out.println("Item (#)\t\tStock\t\tPrice");
		System.out.printf("1. Apple\t\t%d\t\t%.2f\n", apple.getNoOfItems(), apple.getCost());
		System.out.printf("2. Orange\t\t%d\t\t%.2f\n", orange.getNoOfItems(), orange.getCost());
		System.out.printf("3. Mango\t\t%d\t\t%.2f\n", mango.getNoOfItems(), mango.getCost());
		System.out.printf("4. Punch\t\t%d\t\t%.2f\n", punch.getNoOfItems(), punch.getCost());
		System.out.print("\nPlease make your choice! (1-4): ");
		menuChoice = k.nextLine();
		readInput(menuChoice);
	}
	
	public static void readInput(String input) {
		int choice;
		Dispenser juiceChoice = null;
	
		try {
			choice = Integer.parseInt(input);
		}catch(NumberFormatException e) {
			System.out.println("\nThe inputted choice is invalid! Please try again");
			showStock();
			return;
		}
		
		switch(choice) {
			case 1: juiceChoice = apple;
					break;
					
			case 2: juiceChoice = orange;
					break;
					
			case 3: juiceChoice = mango;
					break;
					
			case 4: juiceChoice = punch;
					break;
					
			default: System.out.println("\nThe inputted choice is invalid! Please try again");
					showStock();
					return;
		}
		
		if(juiceChoice.getNoOfItems() <= 0) {
			System.out.println("\nThat option is out of stock. Sorry. Please choose another.");
			showStock();
			return;
		}else {
			showChoice(juiceChoice, choice);
		}
	}
	
	public static void showChoice(Dispenser juice, int choice) {
		String purchaseAmount;
		System.out.println("\n\nYour selected item is:");
		System.out.println("\nItem\t\tStock\t\tPrice");
		System.out.printf("%s\t\t%d\t\t%.2f\n", getJuiceName(choice), juice.getNoOfItems(), juice.getCost());
		System.out.print("\n\nHow many would you like to buy? ");
		purchaseAmount = k.nextLine();
		processPurchase(juice, purchaseAmount);
		
	}
	
	public static void processPurchase(Dispenser juice, String input) {
		int choice = Integer.parseInt(input);
		
		try {
			choice = Integer.parseInt(input);
		}catch(NumberFormatException e) {
			System.out.println("\nThe inputted choice is invalid! Please try again");
			showChoice(juice, choice);
			return;
		}
		
		if(choice > juice.getNoOfItems()) {
			System.out.printf("\nYour order exceeds the current stock. Please try again. Max: %d stock/s\n", juice.getNoOfItems());
			showChoice(juice, choice);
			return;
		}else {
			purchaseItems(juice, choice);
		}
	}
	
	public static void purchaseItems(Dispenser juice, int choice) {
		double cashReceived;
		
		System.out.printf("\nThe total cost is %.2f. Please enter amount to pay.", (juice.getCost()*choice));
		
		while(true) {
		if(k.hasNextDouble()){
			cashReceived = k.nextDouble();
			k.nextLine();
			
			if (cashReceived < (juice.getCost()*choice)) {
				System.out.printf("\nInsufficient amount. Please provide at least %.2f", (juice.getCost()*choice));
			}else{
				register.acceptAmount(cashReceived);
				juice.makeSale(choice);
				System.out.printf("\nYour change is %.2f", returnChange(cashReceived, juice.getCost()*choice));
			}
		}else {
			System.out.printf("\nInvalid input. Please try again");
			k.next();
		}
		}	
	}
	
	public static double returnChange(double amountIn, double cost) {
		return amountIn-cost;
	}
	
	private static String getJuiceName(int choice) {
		switch(choice) {
		case 1: return "Apple";
		
		case 2: return "Orange";
		
		case 3: return "Mango";
		
		case 4: return "Punch";
				
		default: return "Unknown";
		}
	}
	
	
}