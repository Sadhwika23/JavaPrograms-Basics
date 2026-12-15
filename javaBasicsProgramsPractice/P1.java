package javaBasicsProgramsPractice;

public class P1 {
	String name;
	int age;
	double marks;
	char grade;
	
	P1(String name,int age,double marks,char grade){
		this.name = name;
		this.age = age;
		this.marks = marks;
		this.grade = grade;
	}

	public static void main(String[] args) {
		P1 p = new P1("sadhwika", 21 , 90.00,'A');
		p.displayDetails();
		
		P1 p1 = new P1 ("satwika", 22 , 98.00,'B');
		p1.displayDetails();

	}
	void displayDetails() {
		System.out.println("Student details:");
		System.out.println("Name: "+name);
		System.out.println("age: "+age);
		System.out.println("marks: "+marks);
		System.out.println("grade: " +grade);
		System.out.println();
		}
	}
