//yea whatever

public class ScentedCandle extends Candle{
	
	private String scent;
	
	public ScentedCandle() {
		super();
		scent="";
	}
	
	public ScentedCandle(String colorIn, double heightIn, String scentIn) {
		super(colorIn, heightIn);
		scent=scentIn;
	}
	
	public void setScent(String scentIn) {
		scent=scentIn;
	}
	
	public String getScent() {
		return scent;
	}
	
	@Override
	public void setHeight(double heightIn) {
		height = heightIn;
		price=height*3;
	}	
}