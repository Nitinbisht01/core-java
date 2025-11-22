package com.collection;

public class Employee {

	private String name,dept;
	private float salary;
	
	public String toString()//Super class object-> calls automatically
	//it is used to give a string in return instead of hash value of reference variable 
	//gets called as soon as we print the reference variable 
	{
		return " Employee data"+name+dept+salary;
		
	}
	
	public Employee() {
		
		// TODO Auto-generated constructor stub
	}
	public Employee(String name, String dept, float salary) {
		
		this.name = name;
		this.dept = dept;
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	
}
