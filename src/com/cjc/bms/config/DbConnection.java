package com.cjc.bms.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

	public static Connection getConnection() 
	{
		Connection con = null;
		try {
			//Step 1 : Load database Driver class.
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Step 2 : Establish Database Connection.
		String url = "jdbc:mysql://localhost:3306/reg35";
		String uname = "root";
		String pass = "Anujkarpe@30";
		
		con = DriverManager.getConnection(url,uname,pass);
		
		
		
		}
		catch(ClassNotFoundException e)
		{
			System.out.println(e.getMessage());
		}
		catch(SQLException e)
		{
			System.out.println(e.getMessage());
		}
		return con;
	}
}
