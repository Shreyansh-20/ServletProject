package com.shre.mvc.dao;

import java.sql.SQLException;
import java.util.List;

import com.shre.mvc.model.Employee;

public interface Empdao {

	Boolean setData(Employee employee) throws SQLException;
	
	List<Employee> getAllEmployees()throws SQLException;
	

	Boolean updateData(Employee emp) throws SQLException;
	Boolean deletedata(int empNo) throws SQLException;
}
