//turn this tv off turn this tv off
package music;

class Pop extends Music{
	
	public Pop() {
		super();
		price = 4.99;
	}
	
	public Pop(String titleIn) {
		super(titleIn);
		price = 4.99;
	}
	
	@Override
	public void setPrice() {
		price = 4.99;
	}
		
}