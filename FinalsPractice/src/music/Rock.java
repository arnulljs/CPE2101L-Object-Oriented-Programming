//bing bang bing bap bim bap boom
package music;

class Rock extends Music{
	
	public Rock() {
		super();
		price = 7.99;
	}
	
	public Rock(String titleIn) {
		super(titleIn);
		price = 7.99;
	}
	
	@Override
	public void setPrice() {
		price = 7.99;
	}
		
}