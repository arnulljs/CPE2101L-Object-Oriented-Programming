package ajcn;

public class HeadsOrTails{
	private double random=0.0;
	private int heads=0;
	private int tails=0;
	private final int flips=2000000;
	
	public void setHeads(int head) {
		heads=head;
	}
	
	public void setTails(int tail) {
		tails=tail;
	}
	
	public int getHeads() {
		return heads;
	}
	
	public int getTails() {
		return tails;
	}
	
	public void coinFlip() {
		for(int i=1; i<=flips; i++) {
			random=Math.random();
				
			if(random<0.5) {
				heads++; //Increment heads
			}
			else {
				tails++; //Increment tails
			}
		}
		printResult();
	}
	
	private void printResult() {
		//Results print
		System.out.println("Heads: "+ heads); 
		System.out.println("Tails: "+ tails);
	}
}