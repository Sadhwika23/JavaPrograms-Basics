package javaBasicsProgramsPractice;

public class Student {
	String name ;
	int rollno ;
	static int studentCount = 0 ;
	
	static void displayStudentCount() {
		System.out.println(studentCount);
	}
	
	
	
	Student(String name , int rollno){
		this.name = name;
		this.rollno = rollno;
		studentCount+=1;
		
		
	}
	public static void main(String[] args) {
		System.out.println("Student count: "+studentCount);
		
		Student s = new Student("Sadhwika" , 33);
		s.displayDetails();
		
		Student s1 = new Student ("honey" , 12);
		s1.displayDetails();
		
		Student s2 = new Student("Harshini" , 45);
		s2.displayDetails();
		
		Student.displayStudentCount();
		System.out.println("Total Student Count: "+Student.studentCount);

	}
	
	void displayDetails() {
		System.out.println(name);
		System.out.println(rollno);
		
		
		System.out.println();
	}

}
