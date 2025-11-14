package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.tap.dao.EmployeeDAO;
import com.tap.model.Employee;

public class EmployeeDAOImpl implements EmployeeDAO {

	private static final String URL = "jdbc:mysql://localhost:3306/jee_jun";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "Mahesh@1234";
	private static final String INSERT = "INSERT into employee(id,name,email,address,department,age) "
			+ "Values(?,?,?,?,?,?)";

	@Override
	public void addEmployee(Employee e) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			
			PreparedStatement pts = con.prepareStatement(INSERT);
			
			pts.setInt(1, e.getId());
			pts.setString(2, e.getName());
			pts.setString(3, e.getEmail());
			pts.setString(4, e.getAddress());
			pts.setString(5, e.getDepartment());
			pts.setInt(6, e.getAge());
			
			int res = pts.executeUpdate();
			
			System.out.println(res);
			
		}
		catch (ClassNotFoundException e1) {
			e1.printStackTrace();
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		
	}

}
