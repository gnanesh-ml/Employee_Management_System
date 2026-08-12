package com.project.operations;

import java.sql.*;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		
		
		
		EmployeeDAO dao = new EmployeeDAO();
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("\n**************Employee Management System**************");
			System.out.println("1. Add Employee");
			System.out.println("2. Display Employees");
			System.out.println("3. Search Employee");
			System.out.println("4. Update Employee");
			System.out.println("5. Delete Employee");
			System.out.println("6. Exit");
			
			System.out.print("Enter Choice: ");
			
			int choice = sc.nextInt();
			
			switch(choice) {
			
			case 1:
				
				System.out.print("Enter ID: ");
				int id = sc.nextInt();
				
				sc.nextLine();
				
				System.out.print("Enter Name: ");
				String name = sc.nextLine();
				
				System.out.print("Enter Salary: ");
				int salary = sc.nextInt();
				
				Employee employee = new Employee(id,name,salary);
				
				dao.addEmployee(employee);
				
				break;
				
			case 2:
				dao.displayEmployees();
				
				break;
			case 3:
				System.out.print("Enter Employee ID to Search: ");
				int searchid = sc.nextInt();
				
				dao.searchemployee(searchid);
				break;
			case 4:
				System.out.print("Enter new id: ");
				int updateid = sc.nextInt();
				
				sc.nextLine();
				
				System.out.print("Enter new Name: ");
				String updatename = sc.nextLine();
				
				System.out.print("Enter new Salary: ");
				int updatesalary = sc.nextInt();
				
				Employee upemployee = new Employee(updateid,updatename,updatesalary);
				
				dao.updateemployee(upemployee);
				break;
				
			case 5:
				
				System.out.print("Enter Employee ID to delete: ");
				int deleteid = sc.nextInt();
				
				dao.deleteStudent(deleteid);
				break;
			
			case 6:
				
				System.out.println("Thank You");
				sc.close();
				
				System.exit(0);
				
			default:
				System.out.println("Invalid Choice..");
			
			}
			
		}
		
		
	}
	
	
	
	
	
}
