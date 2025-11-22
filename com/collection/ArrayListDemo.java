package com.collection;
import java.util.*;
public class ArrayListDemo {

	public static void main(String[] args) {
		
		ArrayList<String> nameList=new ArrayList<>();//creating object for collection
	
		nameList.add("Shakti");
		nameList.add("Cummins");
		nameList.add("Mari");
		
		System.out.println(nameList);
		for(String name:nameList) {
		
		System.out.println(name);
		}
		
		System.out.println("--------traditional for loop--------------");
		
		for(int i=0;i<nameList.size();i++)
		{
			String nm=nameList.get(i);
			
			System.out.println("Hello "+nm);
		}
	}
	
}
