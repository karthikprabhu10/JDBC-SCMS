package menu;

import java.util.Scanner;

import com.jsp.crud.CrudStudent;

public class StudentCrudMenu {
	public static void studentDriver(Scanner sc) {
		String name, email, dob;
		int id;

		System.out.println("\n----------------------Student CRUD--------------------------");
		System.out.println("1. Create Student Rec\t  2. Update Student Rec");
		System.out.println("3. Delete Student Rec\t  4. Fetch Student Rec by ID");
		System.out.println("5. Fetch All Student Rec");
		System.out.print("Enter Your Choice -> ");

		switch (sc.nextInt()) {
		case 1: {
			System.out.println("\n------Create New Student------");
			System.out.print("Student id: ");
			id = sc.nextInt();
			sc.nextLine();

			System.out.print("Name: ");
			name = sc.nextLine();

			System.out.print("Email: ");
			email = sc.nextLine();

			System.out.print("DOB: ");
			dob = sc.nextLine();

			if (CrudStudent.createStudent(id, name, email, dob)) {
				System.out.println("Student Record Created");
			} else {
				System.err.println("Error occured try again");
			}
			break;
		}
		case 2: {
			System.out.println("\n------Update Student Record------");
			System.out.print("Student ID: ");
			id = sc.nextInt();
			sc.nextLine();

			if (CrudStudent.updateStudent(id, sc)) {
				System.out.println("Student Record Updated");
			} else {
				System.err.println("Error occured try again");
			}
			break;
		}
		case 3: {
			System.out.println("\n------Delete Student Record------");
			System.out.print("Student ID: ");
			id = sc.nextInt();
			sc.nextLine();

			if (CrudStudent.deleteStudent(id, sc)) {
				System.out.println("Student Record Deleted");
			} else {
				System.err.println("Error occured try again");
		}}
				break;
		case 4:  {
			System.out.println("\n------Fetch Student Record------");
			System.out.print("Student ID: ");
			id = sc.nextInt();
			sc.nextLine();
			CrudStudent.fetchById(id, sc);
			break;
		}
		case 5: CrudStudent.fetchall();
				break;
		default: System.err.println("Invalid Selection");
		}
	}
}