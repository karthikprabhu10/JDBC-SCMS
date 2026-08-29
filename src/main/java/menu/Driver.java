//TODO CourseCrudMenue
//TODO CRUD/CrudCourse
package menu;

import java.util.Scanner;

import com.jsp.crud.CrudCourse;
import com.jsp.crud.CrudEnrollment;
import com.jsp.crud.CrudStudent;

import MetaData.DriverMetaData;

public class Driver {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("\n *** Student Course Management System ***");
			System.out.println("1. Admin Menu       2. Student Menu");
			System.out.println("3. System Features");
			System.out.print("Enter Your Choice -> ");
			switch (sc.nextInt()) {
			case 1: adminMenu(sc);
					break;
			case 2: studentMenu(sc);
					break;
			case 3: systemfeatures(sc);
					break;
			default: System.err.println("Invalid Selection Try Again !");
			}
		}
	}

	public static void adminMenu(Scanner sc) {
		System.out.println("\n-----------Admin Menu-----------");
		System.out.println("1. Student CRUD\t  2. Course CRUD");
		System.out.println("3. Enrolment CRUD");
		System.out.print("Enter Your Choice -> ");
		switch (sc.nextInt()) {
		case 1: StudentCrudMenu.studentDriver(sc);
				break;
		case 2: CourseCrudMenu.courseDriver(sc);
				break;
		case 3: EnrollmentMenu.EnrollmentDriver(sc);
				break;
		default: System.err.println("Invalid Selection");
		}
	}

	public static void studentMenu(Scanner sc) {
		int id;
		System.out.println("\n-----------Student Menu-----------");
		System.out.println("1. View Details        2. Update Details");
		System.out.println("3. View All Courses    4. Enroll to Course");
		System.out.println("5. View Enrolled Courses");
		System.out.print("Enter Your Choice -> ");
		switch (sc.nextInt()) {
				case 1: {
					System.out.println("------Student Record------");
					System.out.print("Enter Your ID: ");
					id = sc.nextInt();
					sc.nextLine();
					CrudStudent.fetchById(id, sc);
					break;
				}
						
			case 2: 
					{
						System.out.println("------Update Student Record------");
						System.out.print("Enter Your ID: ");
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
				System.out.println("------View All Courses------");
				CrudCourse.fetchall();
				break;
			}
		case 4: {
			int e_id;
			System.out.println("------Create New Enrollment------\n");
			System.out.print("Student id: ");
			int student_id = sc.nextInt();
			System.out.print("Course id: ");
			int course_id = sc.nextInt();
			e_id=CrudEnrollment.createEnrollment(student_id,course_id,sc);
			if(e_id!=0) {
				System.out.println("Studnet Enrollment Created");
				System.out.println("ENROLLMENT ID: "+e_id);
			}
			else {
				System.err.println("Error occured try again");
			}
			
			
			break;}
		case 5: {
			System.out.println("------Fetch Enrollment Record------");
			System.out.print("Student ID: ");
			int student_id = sc.nextInt();
			CrudEnrollment.fetchById(student_id,sc);
			break;
				}
		default: System.err.println("Invalid Selection Try Again !");
		}
	}

	public static void systemfeatures(Scanner sc) {
		System.out.println("\n-----------System Features-----------");
		System.out.println("1. Batch add students  2. Connection pooling demo");
		System.out.println("3. Metadata");
		System.out.print("Enter Your Choice -> ");
		switch (sc.nextInt()) {
		case 1: if(CrudStudent.batchAdd(sc))
					System.out.println("Students Record Inserted");
				else
					System.err.println("Error occured try again");
				break;
		case 2: {
			System.out.println("Connectin Pool Is Implemnted in: ");
			System.out.println("/SCMS/src/main/java/com/jsp/connection/Resources.java");
				break;}
		case 3: DriverMetaData.driverMeta();
				break;
		default: System.err.println("Invalid Selection Try Again !");
		}
	}
}