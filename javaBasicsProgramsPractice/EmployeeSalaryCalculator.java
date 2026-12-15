package javaBasicsProgramsPractice;

public class EmployeeSalaryCalculator {
	String employeeName;
	int EmpoyeeId;
	double basicSalary;
	double bonus;
	
	EmployeeSalaryCalculator(String employeeName,int EmpoyeeId,double basicSalary,double bonus){
		this.employeeName = employeeName;
		this.EmpoyeeId = EmpoyeeId;
		this.basicSalary = basicSalary;
		this.bonus = bonus;
	}
	
	double calculateTotalSalary() {
		return basicSalary + bonus;
	}
	
	void displayDetails() {
		System.out.println("EmployeeName: "+employeeName);
		System.out.println("EmployeeId: "+EmpoyeeId);
		System.out.println("BasicSalary:"+basicSalary);
		System.out.println("Bonus:" +bonus);
		double TotalSalary = calculateTotalSalary();
				System.out.println("TotalSalary: "+TotalSalary);
				System.out.println();
	}

	public static void main(String[] args) {
		EmployeeSalaryCalculator e = new EmployeeSalaryCalculator("sadhwika", 101, 10000.00, 1000);
		e.displayDetails();
		
		EmployeeSalaryCalculator e1 = new EmployeeSalaryCalculator("Harsha", 102, 45000.00, 1000);
		e1.displayDetails();


	}

}
