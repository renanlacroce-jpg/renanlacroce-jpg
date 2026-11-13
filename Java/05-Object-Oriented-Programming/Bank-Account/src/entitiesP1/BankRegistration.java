package entitiesP1;

public class BankRegistration {
	
	public String  accHolder;
	public char deposit;
	public double depositValue;
	public final int accNumber;
	
	public BankRegistration(int accNumber) {
		this.accNumber = accNumber;
	}
	
	public  void addDeposit(double depositValue) {
		this.depositValue += depositValue;
		
	}
	
	public void removeDeposit(double withdrawValue) {
		depositValue -= withdrawValue + 5;
		
	}
	
	public String toString() {
		return "Account: "
				+ accNumber
				+ ", Holder: "
				+ accHolder
				+ ", Balance: $"
				+ String.format("%.2f", depositValue);
	}
	
		
		
}
	

