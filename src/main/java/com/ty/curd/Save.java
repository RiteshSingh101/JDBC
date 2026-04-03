package com.ty.curd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Save {
	public static void main(String[] args) {
		String url = "jdbc:postgresql://localhost:5432/demo";
		String user = "postgres";
		String password = "root";
		
		try {
			
			// step 1: Load the driver
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loaded");
			
			//step 2: Establish the  connection
			Connection con = DriverManager.getConnection(url,user,password);
			System.out.println("Connection Establish");
			
			//step 3: create a statement
			Statement smt = con.createStatement();
			System.out.println("Statement is Created");
			
			String query = "INSERT INTO student VALUES(103,'Mitesh','mitesh@gmail.com',1234560)";
			
			
			//step 4 execute the query
			//System.out.println(smt.execute(query));
			System.out.println("Record Saved");
			
			//step 5 close the connection
			con.close();
			
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}  catch (SQLException e) {
				e.printStackTrace();
		}
		
		
	}
}
