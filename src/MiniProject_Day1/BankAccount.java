package MiniProject_Day1;

public class BankAccount {
	private double balance;
	private String pin;
	
	public double getBalance() {
		return balance;
	}
	
	public String getPin() {
		return pin;
	}
	public void setBalance(double balance) {
		this.balance=balance;
	}
	public void setPin(String pin) {
		this.pin=pin;
	}
	
	public void deposit(double amount) {
		if(amount>0) {
			this.balance+=amount;
		}
	}
		
	public void withdraw(double amount,String pin1) {
		if(this.pin.equals(pin1)) {
			
		
	
		if(amount>balance) {
			System.out.println("Insufficient amount");
			
		}else {
			this.balance=this.balance-amount;
			System.out.println("Successfully withdraw :"+amount);
		    balanceShow();
		}
		}else {
			System.out.println("try again wrong pin!");
		}
	}
	private void balanceShow() {
		System.out.println("This's your current balance :"+this.getBalance());
		
	}

}
