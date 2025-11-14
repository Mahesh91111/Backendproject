package com.tap.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.tap.daoimpl.EmployeeDAOImpl;
import com.tap.model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String address = req.getParameter("address");
		String department = req.getParameter("department");
		int age = Integer.parseInt(req.getParameter("age"));
		
		
		EmployeeDAOImpl impl = new EmployeeDAOImpl();
		
		Employee emp = new Employee(06, name, email, address, department, age);
		
		impl.addEmployee(emp);
		
		PrintWriter out = res.getWriter();
		
		
		out.println("Hey" + name + "Registation is sucessful");
		
	}

}
