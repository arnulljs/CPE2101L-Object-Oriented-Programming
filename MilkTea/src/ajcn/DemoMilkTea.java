/*
============================================================================
FILE : DemoMilkTea.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION :  Demo main file; A CLI Based Milk Tea Store Demo. Shows Flavor, size, and cost.
COPYRIGHT : November 23, 2024
REVISION HISTORY
Date: 				By: 				Description:
November 23, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

public class DemoMilkTea {
	public static void main(String[] args) {
        // Testing Regular MilkTea for each size
        System.out.println("\n--- Regular MilkTea Order Details ---");
        
        MilkTea regularTeaSmall = new MilkTea();
        regularTeaSmall.setFlavor("Vanilla");
        regularTeaSmall.setCupSize("small");
        printMilkTeaDetails(regularTeaSmall);

        MilkTea regularTeaMedium = new MilkTea();
        regularTeaMedium.setFlavor("Vanilla");
        regularTeaMedium.setCupSize("medium");
        printMilkTeaDetails(regularTeaMedium);

        MilkTea regularTeaLarge = new MilkTea();
        regularTeaLarge.setFlavor("Vanilla");
        regularTeaLarge.setCupSize("large");
        printMilkTeaDetails(regularTeaLarge);

        // Testing PremiumMilkTea for each size
        System.out.println("\n--- Premium MilkTea Order Details ---");

        PremiumMilkTea premiumTeaSmall = new PremiumMilkTea();
        premiumTeaSmall.setFlavor("Matcha");
        premiumTeaSmall.setCupSize("small");
        premiumTeaSmall.setExtraToppings("Tapioca Pearls");
        printMilkTeaDetails(premiumTeaSmall);

        PremiumMilkTea premiumTeaMedium = new PremiumMilkTea();
        premiumTeaMedium.setFlavor("Matcha");
        premiumTeaMedium.setCupSize("medium");
        premiumTeaMedium.setExtraToppings("Brown Sugar Boba");
        printMilkTeaDetails(premiumTeaMedium);

        PremiumMilkTea premiumTeaLarge = new PremiumMilkTea();
        premiumTeaLarge.setFlavor("Matcha");
        premiumTeaLarge.setCupSize("large");
        premiumTeaLarge.setExtraToppings("Cheese Foam");
        printMilkTeaDetails(premiumTeaLarge);
    }

    // Method to print MilkTea details
    public static void printMilkTeaDetails(MilkTea milkTea) {
        System.out.println("=====================================");
        System.out.println("Flavor: " + milkTea.getFlavor());
        System.out.println("Cup Size: " + milkTea.getCupSize());
        System.out.println("Cost: $" + String.format("%.2f", milkTea.getCost()));
        if (milkTea instanceof PremiumMilkTea) {
            PremiumMilkTea premiumMilkTea = (PremiumMilkTea) milkTea;
            System.out.println("Toppings: " + premiumMilkTea.getExtraToppings());
        }
        System.out.println("-------------------------------------\n");
    }
}