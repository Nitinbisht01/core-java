package com.serialization;
import java.io.*;


public class ReadStudent {
public static void main(String[] args) {
	ObjectInputStream ois=null;
	
	try {
		ois=new ObjectInputStream(new FileInputStream("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\Studentdata.txt"));
		Student s1=(Student)ois.readObject();
		//the read object return object class but it is parent class of whole java
		//so we type cast object and use its value in my class name to access the right file
		
		System.out.println("the name of student is "+s1.getName());
		System.out.println("The rollnumber is "+s1.getRollnumber());
		System.out.println("The Weight is "+s1.getWeight());
	} 
	 catch (IOException|ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	finally {
		if(ois!=null)
			try {
				ois.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
	
}
}
