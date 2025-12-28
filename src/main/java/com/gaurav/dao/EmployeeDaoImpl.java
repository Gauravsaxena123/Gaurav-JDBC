package com.gaurav.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.gaurav.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao{
	
	private static final String INSERT_QUERRY="INSERT INTO EMPLOYEE(ID,NAME,GENDER,SALARY) VALUES(%d,'%s','%s',%d)";
	private static final String UPDATE_QUERRY="UPDATE  EMPLOYEE SET NAME='%s',GENDER='%s',SALARY=%d WHERE ID=%d";
	private static final String DELET_QUERRY="DELETE FROM EMPLOYEE WHERE ID=%d";
	private static final String DELETE_QUERRY = null;
	
	



	static Connection connection =null;
	
	static {
		
		try {
			
			 connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root","root");
		} catch (SQLException e) {
			
			e.printStackTrace();
		}

	}
	@Override
	public void saveEmp(Employee e) {
		
		try(Statement statement = connection.createStatement()) {	
			statement.executeUpdate(String.format(INSERT_QUERRY, e.getId(),e.getName(),e.getGender(),e.getSalary()));
			System.out.println("insert into employee(id,name,gender,salary) values (" + e.getId()+ ",'"+e.getName()+"','"+e.getGender()+"',"+e.getSalary()+")");
			

		} catch (SQLException e1) {
			e1.printStackTrace();
		}

		
	}

	@Override
	public void updateEmp(Employee e) throws SQLException {
		
		Statement statement = connection.createStatement();
		statement.executeUpdate(String.format(UPDATE_QUERRY, e.getName(),e.getGender(),e.getSalary(),e.getId()));
			System.out.println("UPDATE_QUERRY, e.getName(),e.getGender(),e.getSalary(),e.getId()))");
	}

	@Override
	public void deleteEmpById(int id) {
		{
			
			try(Statement statement = connection.createStatement()) {	
				statement.executeUpdate(String.format(DELETE_QUERRY, id));
				System.out.println(String.format(DELETE_QUERRY,id));
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}

	
		
	}

	@Override
	public void getEmpById(int id) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void getEmpByName(String name) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Employee> getAllEmp(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void printAllEmps() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Employee> getAllEmp() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

}
