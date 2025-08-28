package com.shre.mvc.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.shre.mvc.dao.Empdao;
import com.shre.mvc.dao.EmpdaoImpl;

public class DeleteEmployeeServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		try {
			int empNo = Integer.parseInt(req.getParameter("empNo"));

			Empdao dao = new EmpdaoImpl();
			boolean isDeleted = dao.deletedata(empNo);

			if (isDeleted) {
				res.sendRedirect("success");
			} else {
				res.sendRedirect("error");
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			res.sendRedirect("error");
		}
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	    try {
	        // Read the empNo parameter from the query string
	        int empNo = Integer.parseInt(req.getParameter("empNo"));
	        
	        Empdao dao = new EmpdaoImpl();
	        boolean isDeleted = dao.deletedata(empNo);

	        if (isDeleted) {
	            res.sendRedirect("success");  
	        } else {
	            res.sendRedirect("error");   
	        }

	    } catch (SQLException | ClassNotFoundException | NumberFormatException e) {
	        e.printStackTrace();
	        res.sendRedirect("error");
	    }
	}

}
