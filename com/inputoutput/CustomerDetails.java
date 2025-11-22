package com.inputoutput;

import java.io.*;

public class CustomerDetails {
	
	public static void main(String[] args) {
		 String name;
		 String phonenumber;
		 String city;
		
	BufferedReader br=null;
	BufferedWriter bw=null;
	try {
	br=new BufferedReader(new InputStreamReader(System.in));
	
	System.out.println("enter the name of person");
	name=br.readLine();
	System.out.println("enter the phone number   of person");
	phonenumber=br.readLine();
	System.out.println("enter the city of person");
	city=br.readLine(); 
	
	bw=new BufferedWriter(new FileWriter("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\Customerdata.txt"));
	bw.write(name);
	bw.newLine();
	bw.write(city);
	bw.newLine();
    bw.write(phonenumber);
    
	
	
	System.out.println("Data taken succesfully ");
	}
	catch(IOException ie) {
		ie.printStackTrace();
	}
	
	finally {
		if(br!=null)
			try {
				br.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		if(bw!=null)
			try {
				bw.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
	
	}
}
