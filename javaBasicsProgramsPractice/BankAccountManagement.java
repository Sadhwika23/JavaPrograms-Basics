package javaBasicsProgramsPractice;

public class BankAccountManagement {

	String accountHolderName;
	long accountNumber;
	double balance;

	BankAccountManagement(String accountHolderName, long accountNumber, double balance) {
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	double deposit(double amount) {
		balance = balance + amount;
		return balance;
	}

	double withdraw(double amount) {
		
		if (balance >= amount) {
			balance = balance - amount;
			return balance;	
		}
		
		else {
			System.out.println("insufficient balance");
		}
		
		return 0.0;
	}

	void displayBalance() {
		System.out.println("accountHolderName: " + accountHolderName);;
		System.out.println("accountNumber: " +accountNumber);
		System.out.println("currentBalance: "+ balance);
		
	}

	public static void main(String[] args) {
		BankAccountManagement b = new BankAccountManagement("Ramesh", 1002321L, 10000.00);
		b.deposit(2000);
		b.withdraw(3000);
		b.withdraw(15000);
		b.displayBalance();
	}

}
