package javaBasicsProgramsPractice;

public class ConstructorChaining {
	String name;
	int age;
	String course;

	public ConstructorChaining() {
		name = "unknown";
		age = 0;
		course = "Not Assigned";
	}

	public ConstructorChaining(String name) {
		this();
		this.name = name;
		
	}

	public ConstructorChaining(String name, int age, String course) {
		
		this("sad");
		this.name = name;
		this.age = age;
		this.course = course;
	}

	public static void main(String[] args) {

		ConstructorChaining c = new ConstructorChaining();
		c.display();

		ConstructorChaining c1 = new ConstructorChaining("sai");
		c1.display();

		ConstructorChaining c2 = new ConstructorChaining("surya", 51, "actor");
		c2.display();
	}

	void display() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(course);
		System.out.println();
	}
}
