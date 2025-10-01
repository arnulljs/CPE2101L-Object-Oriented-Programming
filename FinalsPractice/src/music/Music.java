//MUSTAAAAAAAAAAAAAAAAAAAAAAARRRRDDDDDDDDD
package music;

public abstract class Music{
	
	private String title;
	protected double price;
	
	public Music() {
		title = "";
	}
	
	public Music(String titleIn) {
		title = titleIn;	
	}
	
	public void setTitle(String titleIn) {
		title = titleIn;	
	}
	
	public abstract void setPrice();
	
	public String getTitle() {
		return title;	
	}
	
	public double getPrice() {
		return price;	
	}
	
}

