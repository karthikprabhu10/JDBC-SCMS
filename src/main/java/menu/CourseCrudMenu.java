package menu;

import java.util.Scanner;

import com.jsp.crud.CrudCourse;
import com.jsp.crud.CrudStudent;

public class CourseCrudMenu {
	public static void courseDriver(Scanner sc) {
		String name;
		int id,credits;

		System.out.println("\n----------------------Course CRUD--------------------------");
		System.out.println("1. Create New Course   2. Update Course");
		System.out.println("3. Delete Course       4. Fetch Course by ID");
		System.out.println("5. Fetch All Course");
		System.out.print("Enter Your Choice -> ");
		
		switch (sc.nextInt()) {
		case 1: {
			System.out.println("\n------Create New Course------");
			System.out.print("Enter Course ID: ");
			id=sc.nextInt();
			sc.nextLine();
			System.out.print("Enter Course Name: ");
			name=sc.nextLine();
			
			System.out.print("Enter Course Credits: ");
			credits=sc.nextInt();
			
			if(CrudCourse.createCourse(id, name, credits)) {
				System.out.println("Course Created");
			}
			else {
				System.err.println("Error OOoccured Try Again !");
			}
			break;
			
		}
		case 2: {
			System.out.println("\n------Update Course Record------");
			System.out.print("Course ID: ");
			id = sc.nextInt();
			sc.nextLine();

			if (CrudCourse.updateCourse(id,sc)) {
				System.out.println("Course Record Updated");
			} else {
				System.err.println("Course occured try again");
			}
			break;
		}
		case 3: {
			System.out.println("\n------Delete Course------");
			System.out.print("Course ID: ");
			id = sc.nextInt();
			sc.nextLine();

			if (CrudCourse.deleteCourse(id, sc)) {
				System.out.println("Course Record Deleted");
			} else {
				System.err.println("Course occured try again");
		}
			break;
		}
		case 4:  {
			System.out.println("\n------Fetch Course by ID------");
			System.out.print("Course ID: ");
			id = sc.nextInt();
			sc.nextLine();
			CrudCourse.fetchById(id, sc);
			break;
		}
		case 5:{
			System.out.println("\n------Fetch All Courses------");
			CrudCourse.fetchall();
			break;
		}
		default: System.err.println("Invalid Selection");
		}
	}
	
}
