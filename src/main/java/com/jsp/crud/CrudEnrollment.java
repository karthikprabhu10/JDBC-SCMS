package com.jsp.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.jsp.connection.Resource;

public class CrudEnrollment {
	

	public static int createEnrollment(int student_id, int course_id, Scanner sc) {

	    String query = "INSERT INTO enrollments (student_id, course_id) " +
	                   "VALUES (?, ?) RETURNING id";

	    try (Connection connection = Resource.connection();
	         PreparedStatement preparedStatement = connection.prepareStatement(query)) {

	        preparedStatement.setInt(1, student_id);
	        preparedStatement.setInt(2, course_id);

	        ResultSet resultSet = preparedStatement.executeQuery();

	        if (resultSet.next()) {
	            return resultSet.getInt("id");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return 0;
	}


	
	public static boolean gradeEnrollment(int e_id,Double grade,Scanner sc) {
		
		String query = "UPDATE enrollments SET grade = ? WHERE id = ?";

		 try (Connection connection = Resource.connection();
		      PreparedStatement preparedStatement = connection.prepareStatement(query)) {
		
		     preparedStatement.setDouble(1,grade);
		     preparedStatement.setDouble(2,e_id);
		     
		   return  preparedStatement.executeUpdate()>0;
		     } catch (SQLException e) {
		     e.printStackTrace();
		     return false;
		 }
		
		 
		
	}
	
	public static boolean deleteEnrollment(int e_id,Scanner sc) {
		
		String query = "DELETE FROM enrollments where id=?";

		try (Connection connection = Resource.connection();
			 PreparedStatement preparedStatement = connection.prepareStatement(query)) {
			preparedStatement.setInt(1, e_id);
			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
		e.printStackTrace();
			return false;
		
	}
	}
	
	public static void fetchById(int student_id, Scanner sc) {
	    String query = "SELECT e.id AS enrollment_id, e.course_id, c.name AS course_name, c.credits, e.grade " +
	                    "FROM enrollments e " +
	                    "JOIN courses c ON e.course_id = c.id " +
	                    "WHERE e.student_id = ?";

	    try (Connection connection = Resource.connection();
	         PreparedStatement preparedStatement = connection.prepareStatement(query)) {

	        preparedStatement.setInt(1, student_id);

	        try (ResultSet resultSet = preparedStatement.executeQuery()) {

	            System.out.println("-------------------------------------------------------------------");
	            System.out.printf("%-15s %-12s %-20s %-10s %-8s%n",
	                "Enrollment ID", "Course ID", "Course Name", "Credit", "Grade");
	            System.out.println("-------------------------------------------------------------------");

	            while (resultSet.next()) {
	                System.out.printf("%-15d %-12d %-20s %-10d %-8s%n",
	                    resultSet.getLong("enrollment_id"),
	                    resultSet.getInt("course_id"),
	                    resultSet.getString("course_name"),
	                    resultSet.getInt("credits"),
	                    resultSet.getBigDecimal("grade"));
	            }

	            System.out.println("-------------------------------------------------------------------");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	

}
