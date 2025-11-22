package com.collection;

public class BoxingUnboxing {

	public static void main(String[] args) {
		int i=20;//we can perform operation
		char gender='m';// we can use methods
		
		
		
		Integer integerobj=i;//autoBoxing
		
		Integer ob=new Integer(i);//boxing ->explicitly
		
		Character genderobj=gender;
		
		int j=integerobj.intValue();//auto unboxing
		
		int k=integerobj;//auto unboxing
	}
}
