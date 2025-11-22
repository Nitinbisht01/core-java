package com.collection;
import java.util.*;
public class CourseComparatorDemo {

	public static void main(String[] args) {
		
		CourseComparator cc=new CourseComparator();
		TreeSet<Student> SSet=new TreeSet<>(cc);
		
		
		Student s1=new Student(21, "Jadeja", "BSPORTS");
		SSet.add(s1);
		Student s2=new Student(24, "MANDElA", "BPOLITICS");
		SSet.add(s2);
		Student s3=new Student(21, "AMITABH", "BARTS");
		SSet.add(s3);
		
		System.out.println(SSet);
		System.out.println("________________Fetching Data From tree set using Itreator________________________________________________");
	     
		Iterator<Student> it=SSet.iterator();//it will give the reference of the collection
		//you                 //bag   //me     
		while(it.hasNext()==true) {
			Student s=it.next();//it will fetch the data ->
			
			System.out.println("Name is "+s.getName());
			System.out.println(s.getCourse());
			System.out.println(s.getRollnumber());
		}
		
	}
}
