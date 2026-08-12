package com.project.operations;

import java.sql.*;

public class DBConnection {
	public static final String URL = "jdbc:mysql://localhost/employeedb";
	public static final String USERNAME = "your_username";
	public static final String PASSWORD = "your_password";

	public static Connection getConnection(){
		Connection con = null;
		
		
		try {
			con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
					
		}
		catch(Exception e){
			e.printStackTrace();
			
		}
		return con;
		
	}
	
	
	
}
