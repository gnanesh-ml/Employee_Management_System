package com.project.operations;

public class Employee {
	
	private int id;
	private String name;
	private int salary;
	
	
	public Employee() {
		
	}
	
	public Employee(int id,String name,int salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	// Getter Methods
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public int getSalary() {
		return salary;
	}
	
	
	// Setter Methods
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	//Return toString
	
	public String toString() {
		return id + " : " + name + " : " + salary;
	}

}
