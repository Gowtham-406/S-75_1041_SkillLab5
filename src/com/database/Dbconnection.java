package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
public class Dbconnection 
{
	public static Connection getConnection()throws Exception
	{
		Connection con;
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/fsad-s5","root","venki1234");
		return con;
		
		
	}

}
