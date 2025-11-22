//to take input from the keyboard using

package com.inputoutput;

import java.io.*;

public class KeyboardInput {
	public static void main(String[] args) {
		
		BufferedReader br=null;
		
		try {
			
			br=new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Enter your name");
			String name =br.readLine();//method of buffered reader
			System.out.println("Enter your age ");
			String age = br.readLine();
			
			int a=Integer.parseInt(age);//convert String into integer
			if(a>=18)
				System.out.println("congrats you are adult");
			else
			System.out.println("you are still a child");
			
		}
		catch(IOException ie) {
		ie.printStackTrace();	
		}
	
		finally
		{
			if(br!=null) {
				try {
					br.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}

}
