public class CashRegister{
	
	private double balance;
	
	public CashRegister(){
		balance=500.00;
	}
	
	public CashRegister(double cashIn){
		balance=cashIn;
	}
	
	public double getCurrentBalance() {
		return balance;
	}
	
	public void acceptAmount(double amountIn) {
		balance+=amountIn;
	}
	
	
	
}