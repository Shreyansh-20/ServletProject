package com.shre.mvc.controller;

import com.shre.mvc.dao.Empdao;
import com.shre.mvc.dao.EmpdaoImpl;
import com.shre.mvc.model.Employee;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.List;

public class ViewEmployeeServlet extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

	    res.setContentType("text/html");
	    PrintWriter out = res.getWriter();

	    out.println("<html><head><title>Employee List</title>");
	    out.println("<style>");
	    out.println("body { font-family: Arial, sans-serif; }");
	    out.println("table { width: 80%; margin: 30px auto; border-collapse: collapse; font-family: Arial; }");
	    out.println("th, td { border: 1px solid #ccc; padding: 12px; text-align: center; }");
	    out.println("th { background-color: #2980b9; color: white; }");
	    out.println("a { text-decoration: none; color: #3498db; font-weight: bold; }");
	    out.println(".footer-links { text-align: center; margin-top: 30px; }");
	    out.println(".footer-links a { margin: 0 15px; }");
	    out.println("</style>");
	    out.println("</head><body>");
	    out.println("<h2 style='text-align:center;'>Employee Data</h2>");

	    try {
	        Empdao dao = new EmpdaoImpl();
	        List<Employee> empList = dao.getAllEmployees();

	        if (empList.isEmpty()) {
	            out.println("<p style='text-align:center;'>No employees found.</p>");
	        } else {
	            out.println("<table>");
	            out.println("<tr><th>Emp No</th><th>Name</th><th>Salary</th><th>Update</th><th>Delete</th></tr>");

	            for (Employee emp : empList) {
	                out.println("<tr>");
	                out.println("<td>" + emp.getEmpNo() + "</td>");
	                out.println("<td>" + emp.getEmpName() + "</td>");
	                out.println("<td>" + emp.getEmpSalary() + "</td>");
	                out.println("<td><a href='updateform?empNo=" + emp.getEmpNo() + "'>Update</a></td>");
	                out.println("<td><a href='deleteEmployee?empNo=" + emp.getEmpNo() + "'>Delete</a></td>");
	                out.println("</tr>");
	            }

	            out.println("</table>");
	        }

	        // ✅ Add footer links and "Add Employee" link
	        out.println("<div class='footer-links'>");
	        out.println("<h3>Want to Add a New Employee?</h3>");
	        out.println("<a href='Add.html'>Add Employee</a> | ");
	      
	        out.println("</div>");

	    } catch (Exception e) {
	        out.println("<p style='color:red; text-align:center;'>Error: " + e.getMessage() + "</p>");
	    }

	    out.println("</body></html>");
	}

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        doGet(req, res);
    }
}
