package com.inputoutput;
import java.io.*;
public class FileReading {
public static void main(String[] args) {
	FileInputStream fis=null;
	
	FileOutputStream fos=null;
	
	//create the object
	try {
	fis=new FileInputStream("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\sample.txt");
	
	fos=new FileOutputStream("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\sample1.txt");
	
	int data=0;
	while((data=fis.read())!=-1)
		
	{
	//char data= (char)fis.read();
	char ch=(char)data;
	//System.out.print(ch);
	
	fos.write(data);
	
	}
	System.out.println("File Copied");
	}
	catch(FileNotFoundException fne)
	{
		fne.printStackTrace();
		
	}
	catch(IOException ie)
	{
		ie.printStackTrace();
	}
	finally {
		try {
			if(fis!=null) {
			fis.close();}
			System.out.println("in finally ");
			
			if(fos!=null) {
				fos.close();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
}
