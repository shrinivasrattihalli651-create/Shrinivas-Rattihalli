package bank;

public class Bankdemo {
	private long accno=38340010930l;
	private int pin=2006;
	private double balance=20000;
	
	public long getAccno() {
		return accno;
		
	}
	public int getPin() {
		return pin;
	}
	public double getBalance() {
		return balance;
	}
	public void setAccno(long accno) {
		this.accno=accno;
	}
	public void setPin(int pin) {
		this.pin=pin;
	}
	public void setBalance(double balance)
	{
		this.balance=balance;
	}

}
