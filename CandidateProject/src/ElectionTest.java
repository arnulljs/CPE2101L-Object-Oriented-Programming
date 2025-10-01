public class ElectionTest{
	
	private static Candidate one = new Candidate();
	private static Candidate two = new Candidate();
	private static Candidate three = new Candidate();
	private static Candidate four = new Candidate();
	private static Candidate five = new Candidate();
	private static Election newElection = new Election();
	
		
	public static void main(String[] args) {
		
		newElection = new Election(one, two, three, four, five);
		
		System.out.println("\t\t=====MIDTERM ELECTION VOTING RESULTS=====");		
		System.out.println("Candidate\t\tVotes Received\t\t% of Total Votes");	
		newElection.displayResults();
		System.out.printf("Total\t\t\t%.0f", newElection.totalVotes());
		
		System.out.printf("\n\nThe winner of the election is %s", newElection.findWinner());
		
	}
	
}