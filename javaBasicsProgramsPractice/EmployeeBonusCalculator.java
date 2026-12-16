package javaBasicsProgramsPractice;

public class EmployeeBonusCalculator {

	String employeeName;
	int employeeId;
	double salary;
	int experience;

	EmployeeBonusCalculator(String employeeName, int employeeId, double salary, int experience) {
		this.employeeName = employeeName;
		this.employeeId = employeeId;
		this.salary = salary;
		this.experience = experience;
	}

	double calculateBonus() {
		if (experience >= 10) {
			return (salary * 20 / 100);
		}

		else if (experience >= 5) {
			return (salary * 10 / 100);
		}

		else if (experience >= 2) {
			return (salary * 5 / 100);
		}

		else {
			return 0.0;
		}

	}

	double calculateFinalSalary() {
		return calculateBonus() + salary;
	}

	public static void main(String[] args) {
		EmployeeBonusCalculator e = new EmployeeBonusCalculator("Harsha", 101, 40000, 6);
		e.displayDetails();

		EmployeeBonusCalculator e1 = new EmployeeBonusCalculator("Deepika", 102, 30000, 1);
		e1.displayDetails();

	}

	void displayDetails() {
		System.out.println(employeeName);
		System.out.println(employeeId);
		System.out.println(experience);
		System.out.println(salary);
		double bonus = calculateBonus();
		System.out.println(bonus);
		double finalSalary = calculateFinalSalary();
		System.out.println("After Bonus: "+finalSalary);

		System.out.println();
	}

}
