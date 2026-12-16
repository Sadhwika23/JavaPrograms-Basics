package javaBasicsProgramsPractice;

public class ShoppingCartCalculator {
	String productName;
	double price;
	int quantity;

	public ShoppingCartCalculator(String productName, double price, int quantity) {
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}

	double calculateSubtotal() {
		return price * quantity;
	}

	double calculateDiscount() {
		if (calculateSubtotal() >= 10000) {
			double discount = calculateSubtotal() * 20 / 100;
			return discount;
		}

		else if (calculateSubtotal() >= 5000) {
			double discount = calculateSubtotal() * 10 / 100;
			return discount;
		}

		else {
			return 0.0;
		}
	}

	double calculateFinalAmount() {
		return calculateSubtotal() - calculateDiscount();
	}

	void displayCart() {
		System.out.println("ProductName: "+productName);
		System.out.println("Price: "+price);
		System.out.println("quantity: " +quantity );

		double subtotal = calculateSubtotal();
		System.out.println("subtotal: "+subtotal);

		double discount = calculateDiscount();
		System.out.println("discount: "+discount);

		double finalAmount = calculateFinalAmount();
		System.out.println("FinalAmount: "+finalAmount);
		System.out.println();
	}

	public static void main(String[] args) {
		ShoppingCartCalculator s = new ShoppingCartCalculator("Laptop", 50000.00, 1);
		s.displayCart();
		
		ShoppingCartCalculator s1 = new ShoppingCartCalculator("HeadPhone", 2000.00, 2);
		s1.displayCart();
	}

}
