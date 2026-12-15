package javaBasicsProgramsPractice;

public class Product {
	
	String productName;
	double price;
	int quantity=1;
	
	
	
	//two-arg constructor
	Product(String productName,double price){
		this.productName = productName;
		this.price = price;
	}
	
	// three arg constructor
	Product(String productName,double price,int quantity){
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}
	
	public static void main(String[] args) {
		
		
		Product p1 = new Product("Pen" , 10.0);
		p1.displayProduct();
		Product p2 = new Product ("pencil" ,5.0 , 6 );
		p2.displayProduct();

	}
	
	//method1
	double calculateTotal() {
		 return price* quantity;
	}
	
	void displayProduct() {
		System.out.println("ProductName: " +productName );
		System.out.println("Price: "+ price);
		System.out.println("quantity:" +quantity);
		double result = calculateTotal();
		System.out.println(result);
		System.out.println();
	}

}
