package javaBasicsProgramsPractice;

public class ElectricityBillCalculator {
	
	String customerName;
	int meterNumber;
	double unitsConsumed;
	
	ElectricityBillCalculator(String customerName,int meterNumber,double unitsConsumed){
		this.customerName = customerName;
		this.meterNumber = meterNumber;
		this.unitsConsumed = unitsConsumed;
	}
	
	double calculateBill() {
		if(unitsConsumed <= 100) {
			return unitsConsumed*2;
		}
		
		else if(unitsConsumed <= 200) {
			double result = (100 * 2)+(unitsConsumed - 100) *3;
			return result;
		}
		
		else {
			double result = (100 *2)+(100*3)+(unitsConsumed - 200)*5;
			return result;
		}
	}
	
	void displayBill() {
		System.out.println(customerName);
		System.out.println(meterNumber);
		System.out.println(unitsConsumed);
		double totalBill = calculateBill();
		System.out.println(totalBill);
		System.out.println();
	}
	
	public static void main(String[] args) {
		ElectricityBillCalculator e = new ElectricityBillCalculator("Ramesh", 12194, 180);
		e.displayBill();
		
		ElectricityBillCalculator e1 = new ElectricityBillCalculator("Sailaja", 12196, 250);
		e1.displayBill();
	}

}
