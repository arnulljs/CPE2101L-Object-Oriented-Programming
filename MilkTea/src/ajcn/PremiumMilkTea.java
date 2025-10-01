/*
============================================================================
FILE : PremiumMilkTea.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION :  Class file; A CLI Based Milk Tea Store Demo. Shows Flavor, size, and cost.
COPYRIGHT : November 23, 2024
REVISION HISTORY
Date: 				By: 				Description:
November 23, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

class PremiumMilkTea extends MilkTea {
	// Extra toppings for the premium milk tea (e.g., pearls, pudding)
    private String extraToppings;

    /**
     * Default constructor that initializes the PremiumMilkTea with default values:
     * no extra toppings and sets the cup size and cost based on the size.
     */
    public PremiumMilkTea() {
        extraToppings = "None";
    }

    /**
     * Gets the extra toppings for the PremiumMilkTea.
     * @return the extra toppings of the PremiumMilkTea
     */
    public String getExtraToppings() {
        return extraToppings;
    }

    /**
     * Sets the extra toppings for the PremiumMilkTea.
     * @param toppings the toppings to be added to the PremiumMilkTea (e.g., pearls, pudding)
     */
    public void setExtraToppings(String toppings) {
        extraToppings = toppings;
    }

    /**
     * Overrides the setCupSize method from MilkTea to adjust the pricing for PremiumMilkTea.
     * The price is set to PHP2 per oz for PremiumMilkTea, and different prices are set
     * based on the cup size (small = PHP24, medium = PHP32, large = PHP44).
     * @param chosenSize the desired cup size (small, medium, large)
     * @throws IllegalArgumentException if an invalid cup size is provided
     */
    @Override
    public void setCupSize(String chosenSize) {
        super.setCupSize(chosenSize); // Calls the superclass method to handle base cup size logic
        switch (cupSize.toLowerCase()) {
            case "small":
                cost = 12 * 2.0;  // $2 per oz for premium small (12 oz)
                break;
            case "medium":
                cost = 16 * 2.0;  // $2 per oz for premium medium (16 oz)
                break;
            case "large":
                cost = 22 * 2.0;  // $2 per oz for premium large (22 oz)
                break;
            default:
                throw new IllegalArgumentException("Invalid cup size. Choose small, medium, or large.");
        }
    }
}