package com.collection;
import java.util.*;
public class EmployeeDemo {
	
	

	public static void main(String[] args) {
		ArrayList<Employee>empList=new ArrayList<>();
		Scanner sc=new Scanner(System.in);
		for(int i=1;i<=1;i++) {
			System.out.println("Enter name");
			String name=sc.nextLine();
			System.out.println("Enter Dept Name");
			String deptname=sc.nextLine();
			System.out.println("Enter Salary");
			float sal=sc.nextFloat();
			Employee emp=new Employee(name,deptname,sal);
			empList.add(emp);
			sc.nextLine();//to consume the left enter
		}
	 sc.close();
	 
	 System.out.println(empList);
	 
	 System.out.println("Employeee detials are as follows ");
	 for(Employee e:empList) {
		 System.out.println("Employee name is  "+e.getName());
		 System.out.println("Employee department is "+e.getDept());
		 System.out.println("Employee slary is "+e.getSalary());
	 }
	}
}
