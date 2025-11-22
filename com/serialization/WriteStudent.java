package com.serialization;
import java.io.*;
public class WriteStudent {
public static void main(String[] args) {
	
	Student s=new Student("Starc","java","MIT",2101);
	s.setWeight(76.3f);
	ObjectOutputStream oos=null;
	try {
		oos=new ObjectOutputStream(new FileOutputStream("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\Studentdata.txt"));
		oos.writeObject(s);
		System.out.println("text written Sucessfully");
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} 
	finally {
		if(oos!=null) {
			try {
				oos.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
			
	
}
}
