package com.serialization;

import java.io.*;

public class HotelFinder {
  
	public static void main(String[] args) {
	ObjectInputStream ois=null;
	
	try {
		
	ois=new ObjectInputStream(new FileInputStream("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\Hotel_details.txt"));
	Hotel h=(Hotel)ois.readObject();
	
	System.out.println(h.getName());
	System.out.println(h.getCity());
	System.out.println(h.getRating());
	}
	catch(IOException|ClassNotFoundException ic){
		ic.printStackTrace();
	}
	finally {
		if(ois!=null) {
		try {
			ois.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
	
	}
}
