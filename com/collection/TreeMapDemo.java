package com.collection;
import java.util.*;
import java.util.Map.Entry;
public class TreeMapDemo {
public static void main(String[] args) {
	

	TreeMap<String,String>courseMap=new TreeMap<>();
	courseMap.put("c1","Java");
	courseMap.put("c1","Core Java");//it will over write the data of above
	courseMap.put("c3","Python");
	courseMap.put("c4","Mern");
	courseMap.put("c5","Spring");
	
	System.out.println(courseMap);
	System.out.println("____________________________Fetching Data From Tree Map______________________________________");
	//it will return the set of every entry
	for(Entry<String,String> e:courseMap.entrySet()) {
	String courseCode=e.getKey();
	String courseName=e.getValue();
	System.out.println(courseCode+","+courseName);
	}
}
}