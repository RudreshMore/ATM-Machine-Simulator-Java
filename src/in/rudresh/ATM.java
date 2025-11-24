package in.rudresh;

public class ATM {
	private double balance;
	private int pin;

	public ATM(double balance, int pin) {
		this.balance = balance;
		this.pin = pin;
	}

	public boolean verifyPin(int enteredPin) {
		return this.pin == enteredPin;
	}

	public double getBalance() {
		return balance;
	}

	public void deposit(double amount) {
		balance += amount;
	}

	public boolean withdraw(double amount) {
		if (amount <= balance) {
			balance -= amount;
			return true;
		}
		return false;
	}

	public void changePin(int newPin) {
		this.pin = newPin;
	}
}
