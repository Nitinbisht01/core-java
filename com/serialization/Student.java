package com.serialization;

import java.io.Serializable;

public class Student implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String name,course,college;
	private int rollnumber;
	private transient float weight;//it will not get stored in file
	
	
	public float getWeight() {
		return weight;
	}


	public void setWeight(float weight) {
		this.weight = weight;
	}


	public Student() {
		System.out.println("in default constructor");
	}
	
	
	public Student(String name, String course, String college, int rollnumber) {
		
		this.name = name;
		this.course = course;
		this.college = college;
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
	public String getCollege() {
		return college;
	}
	public void setCollege(String college) {
		this.college = college;
	}
	public int getRollnumber() {
		return rollnumber;
	}
	public void setRollnumber(int rollnumber) {
		this.rollnumber = rollnumber;
	}
	
	

}
