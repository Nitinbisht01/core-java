package com.serialization;

import java.io.*;

public class HotelManager {
public static void main(String[] args) {
	
	ObjectOutputStream oos=null;
	Hotel h1=new Hotel("WildRock", "ramnager", 8.0);
	h1.setTodaysOffer("50% off");
	try {
		oos=new ObjectOutputStream(new FileOutputStream("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\Hotel_details.txt"));
		oos.writeObject(h1);
		
		System.out.println("the Data is written ");
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	finally {
		if(oos!=null)
		{
			try {
				oos.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
}
}
