package com.inputoutput;
import java.io.*;
import java.util.Scanner;
public class WritePersonData {
	public static void main(String[] args) {
		String name,city,address;
		FileWriter fw=null;
		
		Scanner sc=new Scanner(System.in);
		
		
		try {
			fw=new FileWriter("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\personalData.txt",true);
			
			long t1=System.currentTimeMillis();
			
         for (int i=1;i<=3;i++) {
			System.out.println("please enter the person name:");
			name =sc.nextLine();
			System.out.println("please enter the person Current city:");
			city=sc.nextLine();
			System.out.println("pleas enter the address ");
			address=sc.nextLine();
			
			
			
			fw.write("Name is "+name+"\n" );
			fw.write("City : "+city +"\n");
			fw.write("Address is "+address);
         
			System.out.println("print text is written sucessfully");
         }	
         
         
         sc.close();
		long t2=System.currentTimeMillis();
		System.out.println("total time takken=" + (t2-t1));
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			if(fw!=null) {
				try {
					fw.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
			System.out.println("finally is run");
		}
		
		
		
	}

}
