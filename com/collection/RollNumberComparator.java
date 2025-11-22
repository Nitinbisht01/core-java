package com.collection;

import java.util.Comparator;

public class RollNumberComparator implements Comparator<Student> {

	@Override
	public int compare(Student s1, Student s2) {
		int rollnum1=s1.getRollnumber();
		int rollnum2=s2.getRollnumber();
		int result=0;
		if(rollnum1==rollnum2)
		{
			result=0;
		}
		if(rollnum1>rollnum2)
		{
			result=1;
		}
		if(rollnum1<rollnum2)
		{
			result=-1;
		}
		
		return result;
	}

}
