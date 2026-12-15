package javaBasicsProgramsPractice;

public class Employee {
	String EmpName;
	int EmpId;
	double Salary;
	
	Employee(String EmpName,int EmpId,double Salary){
		this.EmpName = EmpName;
		this.EmpId= EmpId;
		this.Salary = Salary;
	}
	public static void main(String[] args) {
		Employee e = new Employee("Ramesh", 101, 600000.00);
		e.displayEmployeeDetails();
		
		Employee e1 = new Employee("sadhwika", 102, 300000.00);
		e1.displayEmployeeDetails();
		
		

	}
	
	double calculateAnnualSalary() {
		return  Salary*12;
	}
	
	void displayEmployeeDetails() {
		System.out.println("EmpName: "+EmpName);
		System.out.println("EmpId: "+EmpId);
		System.out.println("Salary: "+Salary);
		double result = calculateAnnualSalary();
		System.out.println("AnnualSalary:"+result);
		System.out.println();
	}

}
