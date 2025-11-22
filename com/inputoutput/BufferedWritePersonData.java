package com.inputoutput;
import java.io.*;
import java.util.Scanner;
public class BufferedWritePersonData {
	public static void main(String[] args) {
		String name,city,address;
		FileWriter fw=null;
		BufferedWriter bw=null;
		
		Scanner sc=new Scanner(System.in);
		
		
		try {
			fw=new FileWriter("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\personalData.txt",true);
			long t1=System.currentTimeMillis();
			bw=new BufferedWriter(fw);
			
         for (int i=1;i<=3;i++) {
			System.out.println("please enter the person name:");
			name =sc.nextLine();
			System.out.println("please enter the person Current city:");
			city=sc.nextLine();
			System.out.println("pleas enter the address ");
			address=sc.nextLine();
			
			
			
			bw.write("Name is "+name );
			bw.newLine();
			bw.write("City : "+city );
			bw.newLine();
			bw.write("Address is "+address);
         bw.newLine();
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
