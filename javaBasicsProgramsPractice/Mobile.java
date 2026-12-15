package javaBasicsProgramsPractice;

public class Mobile {
	String brand ;
	double price ;
	static int discount = 10 ; 
	
	Mobile(String brand , double price){
		this.brand = brand;
		this.price = price;
	}
	public static void main(String[] args) {
		Mobile m = new Mobile("poco" , 15000.00);
		m.displayDetails();
		
		Mobile m1 = new Mobile("realme" , 20000.00);
		m1.displayDetails();
		
		Mobile.changeDiscount(20);
		m.displayDetails();
		m1.displayDetails();
		
		
	}
	
	static void changeDiscount(int newDiscount) {
		discount = newDiscount;
	}
	void displayDetails() {
		System.out.println("Brand: "+brand);
		System.out.println("price: "+price);
		double DiscountedPrice = price - ((price * discount)/100);
		System.out.println("FinalPrice :"+DiscountedPrice);
		System.out.println();
	}

}
