package com.jsp.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.jsp.connection.Resource;

public class CrudCourse {
	public static boolean createCourse(int id,String name,int credit) {
		
		String query = "INSERT INTO courses (id, name,credits) VALUES (?, ?, ?)";
		try (Connection connection = Resource.connection();
				 PreparedStatement preparedStatement = connection.prepareStatement(query)) {

				preparedStatement.setInt(1, id);
				preparedStatement.setString(2, name);
				preparedStatement.setInt(3, credit);

				return preparedStatement.executeUpdate() > 0;
				

			} catch (SQLException e) {
				e.printStackTrace();
			}
		
		
		return false;
	}
	
	public static boolean updateCourse(int id, Scanner sc) {
    String col = "";
    String data = "";
    int creditData = 0;
    boolean isInt = false;

    System.out.println("1. Update Course Id\t  2. Update Course Name");
    System.out.println("3. Update Course Credit");

    switch (sc.nextInt()) {
    case 1:
        col = "id";
        sc.nextLine();
        System.out.print("Enter Course Id: ");
        data = sc.nextLine();
        break;
    case 2:
        col = "name";
        sc.nextLine();
        System.out.print("Enter Course Name: ");
        data = sc.nextLine();
        break;
    case 3:
        col = "credits";
        sc.nextLine();
        System.out.print("Enter Course Credit: ");
        creditData = sc.nextInt();
        isInt = true;
        break;
    default:
        System.err.println("Invalid Selection");
        return false;
    }

    String query = "UPDATE courses SET " + col + " = ? WHERE id = ?";

    try (Connection connection = Resource.connection();
         PreparedStatement preparedStatement = connection.prepareStatement(query)) {

        if (isInt) {
            preparedStatement.setInt(1, creditData);
        } else {
            preparedStatement.setString(1, data);
        }
        preparedStatement.setInt(2, id);

        return preparedStatement.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
	
	public static boolean deleteCourse(int id,Scanner sc) {
		
		String query ="DELETE FROM courses where id=?";
		try(Connection connection =Resource.connection();
				PreparedStatement preparedStatement=connection.prepareStatement(query);){
			preparedStatement.setInt(1, id);
			return preparedStatement.executeUpdate()>0;
		}catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
		
		
	}
	
	public static boolean fetchById(int id,Scanner sc) {
		String query ="SELECT * FROM courses where id=?";
		try(Connection connection =Resource.connection();
				PreparedStatement preparedStatement=connection.prepareStatement(query);){
			preparedStatement.setInt(1, id);
			 ResultSet resultSet = preparedStatement.executeQuery();
		        System.out.println("----------------------------------------------------------------");
		        System.out.printf("%-5s %-20s %-10s%n", "ID", "Name", "Credits");
		        System.out.println("----------------------------------------------------------------");
			while(resultSet.next()) {
				System.out.printf("%-5d %-20s %-10d%n",
		                resultSet.getInt(1),
		                resultSet.getString(2),
		                resultSet.getInt(3));
			}
			 System.out.println("----------------------------------------------------------------");
			return true;
		}catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
		
		
		
	}
	public static void fetchall() {
	    String query = "SELECT id, name, credits FROM courses";
	    try (Connection connection = Resource.connection();
	         PreparedStatement preparedStatement = connection.prepareStatement(query)) {

	        ResultSet resultSet = preparedStatement.executeQuery();

	        System.out.println("------------------------------------");
	        System.out.printf("%-5s %-20s %-10s%n", "ID", "Name", "Credits");
	        System.out.println("------------------------------------");

	        while (resultSet.next()) {
	            System.out.printf("%-5d %-20s %-10d%n",
	                resultSet.getInt(1),
	                resultSet.getString(2),
	                resultSet.getInt(3));
	        }

	        System.out.println("------------------------------------");

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
}
