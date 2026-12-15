package javaBasicsProgramsPractice;

public class Calculator {
	
	String operation ;
	
	//no-arg constructor
	Calculator(){
		 operation = "Addition" ;
	}
	
	// one arg constructor
	Calculator(	String operation){
		this.operation = operation;
	}
	

	public static void main(String[] args) {
		Calculator c = new Calculator();
		c.displayOperation();
		
		Calculator c1 = new Calculator("mutiplication");
		c1.displayOperation();
	}
	
	//method1
	int add(int a,int b) {
		return a+b;
	}
	
	//method2
	int add(int a,int b,int c) {
		return a+b+c;
	}
	
	//method3
	void displayOperation() {
		System.out.println("operation: "+operation);
		int method1 = add(10,20);
		System.out.println(method1);
		int  method2 = add(10,20,30);
		System.out.println(method2);
	}
}
