package javaBasicsProgramsPractice;

public class ProductInventory {

	String productName;
	int productId;
	double price;
	int quantity;

	ProductInventory(String productName, int productId, double price, int quantity) {
		this.productName = productName;
		this.productId = productId;
		this.price = price;
		this.quantity = quantity;
	}

	double calculateTotalValue() {
		return price * quantity;
	}

	int sellProduct(int quantityToSell) {

		if (quantity >= quantityToSell) {
			quantity = quantity - quantityToSell;
			return quantity;
		}

		else {
			System.out.println("Insufficient Stock");
		}

		return 0;
	}

	int restockProduct(int quantityToAdd) {
		quantity = quantity + quantityToAdd;
		return quantity;
	}

	void displayProductDetails() {
		System.out.println(productName);
		System.out.println(productId);
		System.out.println(price);
		System.out.println(quantity);
		double totalinventoryvalue = calculateTotalValue();
		System.out.println(totalinventoryvalue);
	}

	public static void main(String[] args) {
		ProductInventory p = new ProductInventory("laptop", 101, 50000, 10);
		p.sellProduct(3);
		p.sellProduct(8);
		p.restockProduct(5);
		p.displayProductDetails();
	}

}
