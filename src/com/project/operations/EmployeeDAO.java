package com.project.operations;

import java.sql.*;

public class EmployeeDAO {
	
	public void addEmployee(Employee employee) {
		
		Connection con = null;
		PreparedStatement ps = null;
		
		
		try {
			
			con = DBConnection.getConnection();
			String sql = "INSERT INTO employee Values(?,?,?)";
			
			ps = con.prepareStatement(sql);
			
			ps.setInt(1, employee.getId());
			ps.setString(2, employee.getName());
			ps.setInt(3, employee.getSalary());
			
			int rows = ps.executeUpdate();
			
			if(rows>0)
				System.out.println("Employee added Successfully....");
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	public void displayEmployees() {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			con = DBConnection.getConnection();
			
			String sql = "SELECT * FROM employee";
			
			ps = con.prepareStatement(sql);
			
			rs = ps.executeQuery();
			
			while(rs.next()) {
				Employee employee = new Employee(
						rs.getInt("id"),
						rs.getString("name"),
						rs.getInt("salary"));
				System.out.println(employee);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	public void searchemployee(int id) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			con = DBConnection.getConnection();
			
			String sql = "select * from employee where id = ?";
			
			ps = con.prepareStatement(sql);
			
			ps.setInt(1, id);
			
			rs = ps.executeQuery();
			
			if(rs.next()) {
				Employee employee = new Employee(
						rs.getInt("id"),
						rs.getString("name"),
						rs.getInt("salary")
						);
				System.out.println("\nStudent Found...");
				System.out.println(employee);
			}else {
				System.out.println("Student not Found....");
			}
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
		
	}
	
	
	public void updateemployee(Employee employee) {
		Connection con = null;
		PreparedStatement ps = null;
		
		try {
			con = DBConnection.getConnection();
			
			String sql = "update employee set name = ?, salary = ? where id = ?";
			ps = con.prepareStatement(sql);
			
			ps.setString(1,employee.getName());
			ps.setInt(2,employee.getSalary());
			ps.setInt(3,employee.getId());
			
			int rows = ps.executeUpdate();
			
			if(rows>0) {
				System.out.println("Student updated Successfully......");
			}
			else {
				System.out.println("Student not found.....");
			}
			}
		catch(Exception e){
			e.printStackTrace();
		}
		finally {
			
		try {
			if(ps!=null)
				ps.close();
			if(con!=null)
				con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		}
	}
	
	public void deleteStudent(int id) {
		Connection con = null;
		PreparedStatement ps = null;
		
		try {
			con = DBConnection.getConnection();
			
			String sql = "DELETE from employee where id = ?";
			
			ps = con.prepareStatement(sql);
			
			ps.setInt(1, id);
			
			int rows = ps.executeUpdate();
			
			if(rows>0) {
				System.out.println("Student deleted Successfully.....");
			}
			else {
				System.out.println("Student not found......");
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
	}

}
