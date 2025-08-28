package com.shre.mvc.controller;

import java.io.IOException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.shre.mvc.dao.Empdao;
import com.shre.mvc.dao.EmpdaoImpl;
import com.shre.mvc.model.Employee;

public class UpdateServlet extends HttpServlet {

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException
	{
		
		int empNo=Integer.parseInt(req.getParameter("empNo"));
		String empName=req.getParameter("empName");
		Double empSal=Double.parseDouble(req.getParameter("empSalary"));
		
		
		Employee emp=new Employee();
		emp.setEmpNo(empNo);
		emp.setEmpName(empName);
		emp.setEmpSalary(empSal);
		
		try {
			

			Empdao empd=new EmpdaoImpl();
			Boolean isSaved= empd.updateData(emp);
			 if (isSaved) {
		            res.sendRedirect("success");
		        } else {
		            res.sendRedirect("error");
		        }
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
	}
}
