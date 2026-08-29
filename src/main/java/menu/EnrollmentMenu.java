package menu;

import java.util.Scanner;

import com.jsp.crud.CrudEnrollment;
import com.jsp.crud.CrudStudent;

public class EnrollmentMenu {
	public static void EnrollmentDriver(Scanner sc) {
		
		int course_id,student_id;
		double grade;
		int e_id;

		System.out.println("\n----------------------Student CRUD--------------------------");
		System.out.println("1. New Enrollment       2. Update Student Grade");
		System.out.println("3. Delete Enrollment    4. Fetch Student Enrollment");
		System.out.print("Enter Your Choice -> ");

		switch (sc.nextInt()) {
		case 1: {
			System.out.println("\n------Create New Enrollment------");
			System.out.print("Student id: ");
			student_id = sc.nextInt();
			System.out.print("Course id: ");
			course_id = sc.nextInt();
			e_id=CrudEnrollment.createEnrollment(student_id,course_id,sc);
			if(e_id!=0) {
				System.out.println("Studnet Enrollment Created");
				System.out.println("ENROLLMENT ID: "+e_id);

			}
			else {
				System.err.println("Error occured try again");
			}
			
			
			break;
		}
		case 2: {
			System.out.println("\n------Update Student Grade------");
			System.out.print("Enrollment id: ");
			e_id = sc.nextInt();

			System.out.print("Course Grade(<10): ");
			grade = sc.nextDouble();
			
			
				
			
			
			break;
		}
		case 3: {
			System.out.println("\n------Delete Student Record------");
			System.out.print("Enrollmentid: ");
			e_id = sc.nextInt();
			
			
			if(CrudEnrollment.deleteEnrollment(e_id,sc))
				System.out.println("Student Enrollment Deleted");
			else
				System.err.println("Error occured try again");
			break;
			
			
			}
				
		case 4:  {
			System.out.println("\n------Fetch Student Record------");
			System.out.print("Student ID: ");
			student_id = sc.nextInt();
			CrudEnrollment.fetchById(student_id,sc);
			break;
		}
		
		default: System.err.println("Invalid Selection");
		}
	}
}
