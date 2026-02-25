package Task2;

import java.util.Scanner;

public class CalculateStudentGrade {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("*****Student Grade Calculator*******");
		System.out.println("Enter the number of subjects:");
		int sub = sc.nextInt();
		double obtain = 0;
		double total = 0;
		
		System.out.println("Enter the marks obtained in " + sub + " subjects respectively: ");
		for (int i = 0; i < sub; i++) {
			double marks = sc.nextInt();
			obtain += marks;
			total +=100;
		}
	
		double AP = (obtain / total )*100;
		String Grade;
		Grade = ((AP >= 90) ? "A+" : (AP >= 80) ? "A" :(AP>=70)?"B":(AP>=60)?"C":(AP>=50)?"D":(AP>=40)?"E":"Fail");
		System.out.println("Obtain marks = " + obtain);
		System.out.println("Avreage Percentage= " + AP + " %");
		System.out.println("Grade = "+Grade);

	}
}
