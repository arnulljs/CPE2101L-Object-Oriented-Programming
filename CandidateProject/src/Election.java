public class Election{
		
	static Candidate one;
	static Candidate two;
	static Candidate three;
	static Candidate four;
	static Candidate five;
	
	
	public Election() {
		one = new Candidate();
		two = new Candidate();
		three = new Candidate();
		four = new Candidate();
		five = new Candidate();
	}
	
	public Election(Candidate one, Candidate two, Candidate three, Candidate four, Candidate five) {
		this.one = new Candidate("James", (int)(Math.random()*10000));
		this.two = new Candidate("Okarun", (int)(Math.random()*10000));
		this.three = new Candidate("Hans", (int)(Math.random()*10000));
		this.four = new Candidate("Arnold\t", (int)(Math.random()*10000));
		this.five = new Candidate("Ed", (int)(Math.random()*10000));
	}
	
	public static double totalVotes() {
		return (one.getVotes() + two.getVotes() + three.getVotes() + four.getVotes() + five.getVotes());
	}
	
	public static double percentage(Candidate candidate) {
		return ((candidate.getVotes()/totalVotes())*100);
	}
	
	public static String findWinner() {
		int winner = Math.max(one.getVotes(), Math.max(two.getVotes(), Math.max(three.getVotes(), Math.max(four.getVotes(), five.getVotes()))));
		if(winner==one.getVotes()) {
			return one.getName();
		}else if(winner==two.getVotes()) {
			return two.getName();
		}else if(winner==three.getVotes()) {
			return three.getName();
		}else if(winner==four.getVotes()) {
			return four.getName();
		}else {
			return five.getName();
		}
	}
	
	public void displayResults() {
		System.out.printf("%s\t\t\t%d\t\t\t%.2f\n", one.getName(), one.getVotes(), percentage(this.one));
		System.out.printf("%s\t\t\t%d\t\t\t%.2f\n", two.getName(), two.getVotes(), percentage(this.two));
		System.out.printf("%s\t\t\t%d\t\t\t%.2f\n", three.getName(), three.getVotes(), percentage(this.three));
		System.out.printf("%s\t\t%d\t\t\t%.2f\n", four.getName(), four.getVotes(), percentage(this.four));
		System.out.printf("%s\t\t\t%d\t\t\t%.2f\n", five.getName(), five.getVotes(), percentage(this.five));
	}
	
	
}