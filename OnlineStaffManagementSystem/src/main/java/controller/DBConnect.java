package controller;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnect {
	
	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		
		String username = "root";
		String password = "12345";
		
		 Class.forName("com.mysql.jdbc.Driver"); // Ensure the driver is correct
		 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/staff?characterEncoding=utf8", username, password);
			
		 
		 if (con != null) {
		        System.out.println("Database connected successfully!");
		    } else {
		        System.out.println("Failed to connect to the database.");
		    }
		 return con;
				
	}
	
	
	
	

}
