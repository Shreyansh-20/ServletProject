package com.shre.mvc.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.shre.mvc.dao.Empdao;
import com.shre.mvc.dao.EmpdaoImpl;
import com.shre.mvc.model.Employee;

public class UpdateFormServlet extends HttpServlet {
	
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        int empNo = Integer.parseInt(req.getParameter("empNo"));

        

        

        try {
            Empdao dao = new EmpdaoImpl();
            Employee emp = dao.getAllEmployees().stream()
                            .filter(e -> e.getEmpNo() == empNo)
                            .findFirst().orElse(null);

            if (emp == null) {
                out.println("<h3 style='color:red'>Employee not found!</h3>");
                return;
            }

            // ✅ Build HTML form with values pre-filled
            out.println("<html><head><title>Update Employee</title></head><body>");
            out.println("<h2 style='text-align:center;'>Update Employee</h2>");
            out.println("<form action='updateemployee' method='post' style='width:300px;margin:auto;'>");

            out.println("<label>Employee No:</label><br>");
            out.println("<input type='text' name='empNo' value='" + emp.getEmpNo() + "' readonly><br><br>");

            out.println("<label>Employee Name:</label><br>");
            out.println("<input type='text' name='empName' value='" + emp.getEmpName() + "' required><br><br>");

            out.println("<label>Employee Salary:</label><br>");
            out.println("<input type='number' step='0.01' name='empSalary' value='" + emp.getEmpSalary() + "' required><br><br>");

            out.println("<input type='submit' value='Update'>");

            out.println("</form>");
            out.println("</body></html>");
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3 style='color:red'>Error: " + e.getMessage() + "</h3>");
        }
    }
}
