package in.rudresh;

import java.util.*;

public class ATMApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		ATM atm = new ATM(5000, 1234); // initial balance and pin

		System.out.print("Enter your PIN: ");
		int enteredPin = sc.nextInt();

		if (!atm.verifyPin(enteredPin)) {
			System.out.println("Incorrect PIN! Access Denied.");
			return;
		}

		while (true) {
			System.out.println("\n===== ATM Menu =====");
			System.out.println("1. Check Balance");
			System.out.println("2. Deposit Money");
			System.out.println("3. Withdraw Money");
			System.out.println("4. Change PIN");
			System.out.println("5. Exit");
			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.println("Your Balance: " + atm.getBalance());
				break;

			case 2:
				System.out.print("Enter amount to deposit: ");
				double dep = sc.nextDouble();
				atm.deposit(dep);
				System.out.println("Amount deposited successfully!");
				break;

			case 3:
				System.out.print("Enter amount to withdraw: ");
				double wd = sc.nextDouble();
				if (atm.withdraw(wd)) {
					System.out.println("Please collect your cash.");
				} else {
					System.out.println("Insufficient balance!");
				}
				break;

			case 4:
				System.out.print("Enter new PIN: ");
				int newPin = sc.nextInt();
				atm.changePin(newPin);
				System.out.println("PIN changed successfully!");
				break;

			case 5:
				System.out.println("Thank you! Visit again.");
				System.exit(0);

			default:
				System.out.println("Invalid choice! Try again.");
			}
		}
	}
}
