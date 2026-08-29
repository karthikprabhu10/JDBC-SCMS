package com.jsp.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import javax.naming.spi.DirStateFactory.Result;

import com.jsp.connection.Resource;

public class CrudStudent {

	public static boolean createStudent(int id, String name, String email, String dob) {
		String query = "INSERT INTO students (id, name, email, dob) VALUES (?, ?, ?, ?)";
		try (Connection connection = Resource.connection();
			 PreparedStatement preparedStatement = connection.prepareStatement(query)) {

			preparedStatement.setInt(1, id);
			preparedStatement.setString(2, name);
			preparedStatement.setString(3, email);
			preparedStatement.setString(4, dob);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public static boolean updateStudent(int id, Scanner sc) {
		String col = "";
		String data = "";

		System.out.println("1. Update Student Name\t  2. Update Student Email");
		System.out.println("3. Update Student DOB");

		switch (sc.nextInt()) {
		case 1:
			col = "name";
			sc.nextLine();
			System.out.print("Enter Student Name: ");
			data = sc.nextLine();
			break;
		case 2:
			col = "email";
			sc.nextLine();
			System.out.print("Enter Student Email: ");
			data = sc.nextLine();
			break;
		case 3:
			col = "dob";
			sc.nextLine();
			System.out.print("Enter Student DOB: ");
			data = sc.nextLine();
			break;
		default:
			System.err.println("Invalid Selection");
			return false;
		}

		String query = "UPDATE students SET " + col + " = ? WHERE id = ?";

		try (Connection connection = Resource.connection();
			 PreparedStatement preparedStatement = connection.prepareStatement(query)) {

			preparedStatement.setString(1, data);
			preparedStatement.setInt(2, id);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	public static boolean deleteStudent(int id, Scanner sc) {
		String query = "DELETE FROM students where id=?";

		try (Connection connection = Resource.connection();
			 PreparedStatement preparedStatement = connection.prepareStatement(query)) {
			preparedStatement.setInt(1, id);
			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
		e.printStackTrace();
			return false;
		}
		
		
		
		
	}
	
	public static void fetchall() {
		String query = "SELECT id,name,email,dob FROM Students ORDER BY id ASC ";
		try (Connection connection = Resource.connection();
				 PreparedStatement preparedStatement = connection.prepareStatement(query)){
		
		ResultSet resultSet = preparedStatement.executeQuery();
		 System.out.println("----------------------------------------------------------------");
		System.out.printf("%-5s %-15s %-25s %-15s%n",
		        "ID", "Name", "Email", "DOB");
		System.out.println("----------------------------------------------------------------");
		while(resultSet.next()) {
			System.out.printf("%-5d %-15s %-25s %-15s%n",
		            resultSet.getInt(1),
		            resultSet.getString(2),
		            resultSet.getString(3),
		            resultSet.getString(4));
		}
		 System.out.println("----------------------------------------------------------------");
		}catch (SQLException e) {
			e.printStackTrace();
			
		}
		
		
	}
	public static void fetchById(int id,Scanner sc) {
		String query = "SELECT id,name,email,dob FROM Students where id=?";
		try(Connection connection = Resource.connection();
				 PreparedStatement preparedStatement = connection.prepareStatement(query)){
				 preparedStatement.setInt(1, id);
				 ResultSet resultSet = preparedStatement.executeQuery();
				 System.out.println("----------------------------------------------------------------");
				 System.out.printf("%-5s %-15s %-25s %-15s%n",
					        "ID", "Name", "Email", "DOB");
					while(resultSet.next()) {
						System.out.printf("%-5d %-15s %-25s %-15s%n",
					            resultSet.getInt(1),
					            resultSet.getString(2),
					            resultSet.getString(3),
					            resultSet.getString(4));
					}
					 System.out.println("----------------------------------------------------------------");
					 
				 }catch(SQLException e) {
					 e.printStackTrace();
				 }
		
	}
	
	public static boolean batchAdd(Scanner sc) {
		String query = "INSERT INTO students (id, name, email, dob) VALUES (?, ?, ?, ?)";
		try (Connection connection = Resource.connection();
				PreparedStatement preparedStatement = connection.prepareStatement(query)){
			System.out.print("Enter Number Of Students: ");
			int n=sc.nextInt();
			for(int i=0;i<=n;i++) {
				System.out.print("Student ID: ");
				preparedStatement.setInt(1, sc.nextInt());
				sc.nextLine();
				System.out.print("Student Name: ");
				preparedStatement.setString(2, sc.nextLine());
				
				System.out.print("Student Email: ");
				preparedStatement.setString(3, sc.nextLine());
				
				System.out.print("Student DB: ");
				preparedStatement.setString(4, sc.nextLine());
				
				preparedStatement.addBatch();
				System.out.println("Record "+i+" Inseted");
				
				
			}
			preparedStatement.executeBatch();
			return true;
			
		}catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
		
		
		
		
		
	}
}