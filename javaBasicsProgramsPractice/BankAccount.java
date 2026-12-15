package javaBasicsProgramsPractice;

public class BankAccount {
	String accountHolder;
	double balance;
	static String bankName = "SBI";
	
	BankAccount(String accountHolder,double balance){
		this.accountHolder = accountHolder;
		this.balance = balance;
	}
	public static void main(String[] args) {
		BankAccount b = new BankAccount("Akhila" , 10000.00);
		b.displayDetails();
		
		BankAccount b1 = new BankAccount("lalitha" , 20000.00);
		b1.displayDetails();
		
		BankAccount b2 = new BankAccount("prabhatha" , 30000.00);
		b2.displayDetails();
		
		 bankName = "HDFC";
		 b.displayDetails();
		 b1.displayDetails();
		 b2.displayDetails();
	}
	
	void displayDetails() {
		System.out.println("AccountHolder:" +accountHolder);
		System.out.println("Balance: "+balance);
		System.out.println("BankName: "+BankAccount.bankName);
		System.out.println();
	}

}
