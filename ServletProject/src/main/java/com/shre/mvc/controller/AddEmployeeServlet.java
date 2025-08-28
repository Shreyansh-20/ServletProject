package com.shre.mvc.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.shre.mvc.dao.Empdao;
import com.shre.mvc.dao.EmpdaoImpl;
import com.shre.mvc.model.Employee;

public class AddEmployeeServlet extends HttpServlet {

	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
	    try {
	        int empNo = Integer.parseInt(req.getParameter("empNo"));
	        String empName = req.getParameter("empName");
	        double empSalary = Double.parseDouble(req.getParameter("empSalary"));

	        Employee emp = new Employee();
	        emp.setEmpNo(empNo);
	        emp.setEmpName(empName);
	        emp.setEmpSalary(empSalary);

	        Empdao dao = new EmpdaoImpl();
	        boolean isSaved = dao.setData(emp);

	        if (isSaved) {
	            res.sendRedirect("success");
	        } else {
	            res.sendRedirect("error");
	        }

	    } catch (NumberFormatException e) {
	        e.printStackTrace();
	        res.sendRedirect("error"); // Invalid input format
	    } catch (SQLException e) {
	        e.printStackTrace();
	        res.sendRedirect("error"); // DB error
	    } catch (Exception e) {
	        e.printStackTrace();
	        res.sendRedirect("error"); // Catch all
	    }
	}

}
