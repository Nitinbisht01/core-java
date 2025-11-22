package com.collection;
import java.util.*;
public class CourseComparator implements Comparator<Student> {

	@Override
	public int compare(Student s1, Student s2) {
	
		String cname1=s1.getCourse();
		String cname2=s2.getCourse();
		int result=cname1.compareTo(cname2);
		System.out.println("compare result"+result);
		return result;
	}

	
}
