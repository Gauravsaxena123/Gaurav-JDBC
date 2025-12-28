package com.gaurav.dao;

import java.sql.SQLException;
import java.util.List;

import com.gaurav.entity.Employee;

public interface EmployeeDao {

	public void saveEmp(Employee e);
	public void updateEmp(Employee e) throws SQLException;
	public void deleteEmpById(int id) throws SQLException;
	public void getEmpById(int id) throws SQLException;
	public void getEmpByName(String name) throws SQLException;
	public List<Employee> getAllEmp() throws SQLException;
	public void printAllEmps() throws SQLException;
	List<Employee> getAllEmp(String name);
	
}
