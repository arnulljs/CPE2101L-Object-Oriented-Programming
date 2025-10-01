public class Dispenser{
	
	private int numberOfItems;
	private double cost;
	
	public Dispenser() {
		numberOfItems=0;
		cost=0.00;
	}
	
	public Dispenser(int setNoOfItems, double setCost) {
		numberOfItems=setNoOfItems;
		cost=setCost;
	}
	
	public int getNoOfItems() {
		return numberOfItems;
	}
	
	public double getCost() {
		return cost;
	}
	
	public void makeSale(int count) {
		numberOfItems-=count;
	}
	
	
}