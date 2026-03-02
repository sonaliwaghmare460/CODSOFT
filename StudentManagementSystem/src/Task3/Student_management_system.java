package Task3;
import java.util.List;
import java.util.Scanner;


public class Student_management_system {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();
        System.out.print("Enter Your Choice");

        while (true) {
        	 System.out.println("\n1.Add  \n2.Remove  \n3.Search  \n4.Display  \n5.Exit");
             System.out.print("Choice: ");
             int choice = sc.nextInt();
             sc.nextLine();  

             if (choice == 1) {

            	    System.out.print("Enter student name: ");
            	    String name = sc.nextLine();

            	    System.out.print("Enter roll number: ");
            	    int rollNumber = sc.nextInt();
            	    sc.nextLine();

            	    System.out.print("Enter grade: ");
            	    String grade = sc.nextLine();

            	    sms.addStudent(new Student(name, rollNumber, grade));
            	    System.out.println("Student added.");
            	}

            	else if (choice == 2) {

            	    System.out.print("Enter roll number of student to remove: ");
            	    System.out.println(
            	        sms.removeStudent(sc.nextInt()) 
            	        ? "Student removed." 
            	        : "Student not found."
            	    );
            	}

            	else if (choice == 3) {

            	    System.out.print("Enter roll number of student to search: ");
            	    Student s = sms.searchStudent(sc.nextInt());

            	    System.out.println(
            	        s != null 
            	        ? "Student found:\n" + s 
            	        : "Student not found."
            	    );
            	}

            	else if (choice == 4) {

            	    List<Student> list = sms.getAllStudents();

            	    if (list.isEmpty())
            	        System.out.println("No students to display.");
            	    else {
            	        System.out.println("All Students:");
            	        list.forEach(System.out::println);
            	    }
            	}

            	else if (choice == 5) {
            	    System.out.println("Exiting...");
            	    sc.close();
            	    break;
            	}

            	else {
            	    System.out.println("Invalid choice. Please choose again.");
            	}
        }
    }
}


