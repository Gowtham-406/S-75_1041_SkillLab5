package com.main;

import com.employeedao.EmployeeDAO;
import com.entity.Employee;

public class MainApp 
{
	public static void main(String args[])throws Exception
	{
		Employee e1=new Employee();
		e1.eid=1245;
		e1.ename="Balaya";
		e1.esal=20000.56;
		EmployeeDAO.insertData(e1);
	}

}
