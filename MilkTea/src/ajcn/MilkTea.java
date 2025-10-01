/*
============================================================================
FILE : MilkTea.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION :  Class file; A CLI Based Milk Tea Store Demo. Shows Flavor, size, and cost.
COPYRIGHT : November 23, 2024
REVISION HISTORY
Date: 				By: 				Description:
November 23, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

class MilkTea {
	// Flavor of the milk tea
    private String flavor;

    // Size of the cup (small, medium, or large)
    protected String cupSize;

    // Cost of the milk tea based on the size
    protected double cost;

    /**
     * Default constructor that initializes the milk tea with default values:
     * flavor = "Unknown", cup size = "small", and cost = 0.0.
     */
    public MilkTea() {
        flavor = "Unknown";
        cupSize = "small";
        cost = 0.0;
    }

    /**
     * Gets the flavor of the milk tea.
     * @return the flavor of the milk tea
     */
    public String getFlavor() {
        return flavor;
    }

    /**
     * Gets the cup size of the milk tea.
     * @return the cup size of the milk tea (small, medium, large)
     */
    public String getCupSize() {
        return cupSize;
    }

    /**
     * Gets the cost of the milk tea based on the cup size.
     * @return the cost of the milk tea
     */
    public double getCost() {
        return cost;
    }

    /**
     * Sets the flavor of the milk tea to the specified flavor.
     * @param chosenFlavor the desired flavor for the milk tea
     */
    public void setFlavor(String chosenFlavor) {
        flavor = chosenFlavor;
    }

    /**
     * Sets the cup size for the milk tea and adjusts the cost based on the size.
     * The cup size affects the cost of the milk tea (small = PHP12, medium = PHP16, large = PHP22).
     * @param chosenSize the size of the cup (small, medium, or large)
     * @throws IllegalArgumentException if an invalid cup size is provided
     */
    public void setCupSize(String chosenSize) {
        cupSize = chosenSize;
        switch (cupSize.toLowerCase()) {
            case "small":
                cost = 12 * 1.0;  // $1 per oz for small (12 oz)
                break;
            case "medium":
                cost = 16 * 1.0;  // $1 per oz for medium (16 oz)
                break;
            case "large":
                cost = 22 * 1.0;  // $1 per oz for large (22 oz)
                break;
            default:
                throw new IllegalArgumentException("Invalid cup size. Choose small, medium, or large.");
        }
    }
}