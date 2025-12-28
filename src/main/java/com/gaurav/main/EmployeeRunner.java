package com.gaurav.main;

import java.sql.Connection;
import com.gaurav.dao.EmployeeDao;
import com.gaurav.dao.EmployeeDaoImpl;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

import com.gaurav.entity.Employee;

public class EmployeeRunner {

	public static void main(String[] args) throws SQLException{
		
		EmployeeDao edao = new EmployeeDaoImpl();
		
		Employee emp = new Employee(4,"Radhey","female",97000);
		
//		edao.saveEmp(emp);
//		edao.updateEmp(emp);
		edao.deleteEmpById(12);
//		way-2
//		Properties ps = new Properties();
//		ps.put("user", "root");
//		ps.put("password", "root");
		
//		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root","root");
//
//		Statement statement = connection.createStatement();
//		statement.executeUpdate("insert into employee(id,name,gender,salary) values (" + ravi.getId()+ ",'"+ravi.getName()+"','"+ravi.getGender()+"',"+ravi.getSalary()+")");

//		way-3
//		Properties ps = new Properties();
//		ps.put("user", "root");
//		ps.put("password", "root");
//		Driver driver = new Driver();
//		Connection connection = driver.connect("jdbc:mysql://localhost:3306/mydb", ps);
//		Statement statement = connection.createStatement();
//		statement.executeUpdate("insert into employee(id,name,gender,salary) values (" + ravi.getId()+ ",'"+ravi.getName()+"','"+ravi.getGender()+"',"+ravi.getSalary()+")");
//
	
//		DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "root").createStatement().executeUpdate("insert into employee(id,name,gender,salary) value("+ravi.getId()+",'"+ravi.getName()+"','"+ravi.getGender()+"',"+ravi.getSalary()+")");
		

		
	
//		System.out.println("insert into employee(id,name,gender,salary) value("+ravi.getId()+",'"+ravi.getName()+"','"+ravi.getGender()+"',"+ravi.getSalary()+")");
		System.out.println("Query Excuted-----------------");
		

	}

}
