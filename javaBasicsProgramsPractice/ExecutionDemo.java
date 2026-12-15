package javaBasicsProgramsPractice;

public class ExecutionDemo {
	//static block
	static {
		System.out.println("static block");
	}
	
	//instance block
	{
		System.out.println("instance block");
	}
	
	//no-arg constructor
	public ExecutionDemo() {
		System.out.println("constructor");
	}
	
	
	public static void main(String[] args) {
		System.out.println("main method started");
		ExecutionDemo e = new ExecutionDemo();
		ExecutionDemo e1 = new ExecutionDemo();
		System.out.println("main method started");
	}

}
