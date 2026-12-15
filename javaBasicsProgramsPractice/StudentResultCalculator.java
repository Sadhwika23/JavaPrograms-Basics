package javaBasicsProgramsPractice;

public class StudentResultCalculator {
	
	String studentName;
	int rollNo;
	int teluguMarks;
	int englishMarks;
	int mathsMarks;
	
	StudentResultCalculator(String studentName,int rollNo,int teluguMarks,int englishMarks,int mathsMarks){
		this.studentName = studentName;
		this.rollNo= rollNo;
		this.teluguMarks = teluguMarks;
		this.englishMarks = englishMarks;
		this.mathsMarks = mathsMarks;
	}
	
	int calculateTotal() {
		return teluguMarks + englishMarks + mathsMarks;
	}
	
	float calculatePercentage() {
		return (calculateTotal() / 300f) * 100  ;
	}
	
	char calculateGrade() {
		if(calculatePercentage() >= 90) {
			return 'A';
		}
		else if(calculatePercentage() >=75) {
			return 'B';
		}
		else if (calculatePercentage() >= 60) {
			return 'C';
		}
		else if(calculatePercentage() >=40) {
			return 'D';
		}
		else {
			return 'F';
		}
	}
	public static void main(String[] args) {
		StudentResultCalculator s = new StudentResultCalculator("Harsha", 33, 100, 100, 99);
		s.displayResult();
		
		StudentResultCalculator s1 = new StudentResultCalculator("deepika", 21, 30, 10, 23);
		s1.displayResult();

	}
	
	void displayResult() {
		System.out.println(studentName);
		System.out.println(rollNo);
		int total = calculateTotal();
		System.out.println(total);
		
		float percentage = calculatePercentage();
		System.out.println(percentage);
		
		char grade = calculateGrade();
		System.out.println(grade);
		System.out.println();
	}

}
