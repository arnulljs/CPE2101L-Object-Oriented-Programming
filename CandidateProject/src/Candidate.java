public class Candidate{
	
	private String name;
	private int votes;
	
	public Candidate(){
		name="";
		votes=0;
	}
	
	public Candidate(String nameInput, int votesInput){
		name=nameInput;
		votes=votesInput;
	}
	
	public void setName(String nameInput) {
		name=nameInput;
	}
	
	public void setVotes(int votesInput) {
		votes=votesInput;
	}
	
	public String getName() {
		return name;
	}
	
	public int getVotes() {
		return votes;
	}
}