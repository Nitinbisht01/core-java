package com.collection;
import java.util.*;
public class ComparatorDemo {

	public static void main(String[] args) {
		
		//student object
		//rollnumber Comparator
		//TreeSet
		RollNumberComparator rc=new RollNumberComparator();
		
		TreeSet<Student>studentSet=new TreeSet<>(rc);//Parameterized constructor of tree set
		Student s1=new Student(20,"Scott","B.Tech");
		studentSet.add(s1);
		Student s2=new Student(25,"Samson","B.Tech");
		studentSet.add(s2);
		Student s3=new Student(10,"Furgeson","B.Tech");
		studentSet.add(s3);
		Student s4=new Student(18,"Sam","B.Tech");
		studentSet.add(s4);
		
		System.out.println(studentSet);
	}
}
