package com.shre.mvc.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shre.mvc.model.Employee;

public class EmpdaoImpl implements Empdao
{
	private Connection connection;
	private PreparedStatement preparedStatement;
	
	
	public EmpdaoImpl() throws ClassNotFoundException, SQLException {
		connection=MyConnection.getConnection();
	}


	@Override
	public Boolean setData(Employee employee) throws SQLException {
		
		String sql = "INSERT INTO spring (empNo, empName, empSal) VALUES (?, ?, ?)";
		PreparedStatement preparedStatement = connection.prepareStatement(sql);
		preparedStatement.setInt(1, employee.getEmpNo());
		preparedStatement.setString(2, employee.getEmpName());		
		preparedStatement.setDouble(3, employee.getEmpSalary());		
		 int rowsInserted = preparedStatement.executeUpdate();
		 System.out.print(rowsInserted);

		    return rowsInserted > 0;
	}
	
	@Override
	public List<Employee> getAllEmployees() throws SQLException {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM spring";
        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Employee emp = new Employee();
            emp.setEmpNo(rs.getInt("empNo"));
            emp.setEmpName(rs.getString("empName"));
            emp.setEmpSalary(rs.getDouble("empSal"));
            employees.add(emp);
        }

        return employees;
    }


	@Override
	public Boolean updateData(Employee employee) throws SQLException {
	    String sql = "UPDATE spring SET empName = ?, empSal = ? WHERE empNo = ?";
	    PreparedStatement ps = connection.prepareStatement(sql);

	    // ✅ Set parameters BEFORE executing the query
	    ps.setString(1, employee.getEmpName());
	    ps.setDouble(2, employee.getEmpSalary());
	    ps.setInt(3, employee.getEmpNo());

	    // ✅ Execute update
	    int rowsUpdated = ps.executeUpdate();

	    return rowsUpdated > 0;
	}


	@Override
	public Boolean deletedata(int empNo) throws SQLException {
		String sql = "DELETE FROM spring WHERE empNo = ?";
		PreparedStatement ps = connection.prepareStatement(sql);
		ps.setInt(1, empNo);
		 int rowsUpdated = ps.executeUpdate();
		 

		return rowsUpdated > 0;
	}


}
