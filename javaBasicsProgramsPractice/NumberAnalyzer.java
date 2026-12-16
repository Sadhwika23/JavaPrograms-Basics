package javaBasicsProgramsPractice;

public class NumberAnalyzer {
	 int number;
	 
	 
	public NumberAnalyzer(int number) {
		this.number = number;
	}
	
	boolean isPositive() {
		if(number >0) {
			return true;
		}
		return false;
	}
	
	boolean isEven() {
		if(number %2 == 0) {
			return true;
		}
		return false;
	}
	
	boolean isDivisibleBy5() {
		if(number %5 == 0) {
			return true;
		}
		return false;
	}


	public static void main(String[] args) {
		NumberAnalyzer n = new NumberAnalyzer(20);
		n.display();
		
		NumberAnalyzer n1 = new NumberAnalyzer(-7);
		n1.display();
	}
	
	void display() {
		System.out.println("Number: "+ number);
		System.out.println("Postive:" +(isPositive()));
		System.out.println("Even: "+isEven());
		System.out.println("Divisible by 5: "+isDivisibleBy5());
		System.out.println();
	}
	

}
