package com.employeedao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.database.Dbconnection;
import com.entity.Employee;

public class EmployeeDAO 
{
	public static void insertData(Employee e1)throws Exception
	{
		Connection con=Dbconnection.getConnection();
		PreparedStatement ps=con.prepareStatement("insert into employee values(?,?,?)");
		ps.setInt(1, e1.eid);
		ps.setString(2, e1.ename);
		ps.setDouble(3, e1.esal);
		ps.executeUpdate();
		System.out.println("Data inserted Successfully:");
		
		
	}
}
