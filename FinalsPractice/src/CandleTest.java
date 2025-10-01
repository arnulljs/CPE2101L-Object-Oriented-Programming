//yoo ts hella easy ima ace it

public class CandleTest{
public static void main(String[] args) {
	
	Candle newCandle = new Candle();
	ScentedCandle newScented = new ScentedCandle();
	
	
	newCandle.setColor("Pink");
	newCandle.setHeight(7.3);
	newScented.setColor("Orange");
	newScented.setHeight(8.2);
	newScented.setScent("Citrus");
	System.out.println("Regular Candle Order:\nColor: " + newCandle.getColor() + "\nHeight in Inches: " + newCandle.getHeight() + "\nPrice: $" + newCandle.getPrice());
	System.out.println("\nScented Candle Order:\nColor: " + newScented.getColor() + "\nHeight in Inches: " + newScented.getHeight() + "\nScent Flavor: " + newScented.getScent());
	System.out.printf("Price: $%.2f", newScented.getPrice());

	}
}