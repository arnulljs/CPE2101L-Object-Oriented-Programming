//ermmm what the snigma!!

public class Candle {
	
	private String color;
	protected double height;
	protected double price;
	
	public Candle() {
		color = "";
		height = 0;
		price = 0.00;
	}
	
	public Candle(String colorIn, double heightIn) {
		color = colorIn;
		height = heightIn;
		price=height*2;
	}
	
	public void setColor(String colorIn) {
		color = colorIn;
	}
	
	public void setHeight(double heightIn) {
		height = heightIn;
		price=height*2;
	}
	
	public String getColor() {
		return color;
	}
	
	public double getHeight() {
		return height;
	}
	
	public double getPrice() {
		return price;
	}
}