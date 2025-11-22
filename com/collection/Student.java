package com.collection;

public class Student {

	private int rollnumber;
	private String name,course;
	
	
	
	@Override
	public String toString() {
		return "Student [rollnumber=" + rollnumber + ", name=" + name + ", course=" + course + "]\n " ;
	}
	public Student() {
		
		// TODO Auto-generated constructor stub
	}
	public Student(int rollnumber, String name, String course) {
	
		this.rollnumber = rollnumber;
		this.name = name;
		this.course = course;
	}
	public int getRollnumber() {
		return rollnumber;
	}
	public void setRollnumber(int rollnumber) {
		this.rollnumber = rollnumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	
	
}
