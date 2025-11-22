package com.inputoutput;
import java.io.*;


public class ThrowsDemo {

	public static void main(String[] args) throws IOException
	{
		
	readData();	
		
	}
	public static void readData() throws IOException
	{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("enter age");
		int age=Integer.parseInt(br.readLine());
		
		if(age>=18)
		{
			System.out.println("you are adult");
		
		}
		else
		{
			System.out.println("You are still a child");
		}
		br.close();
	}
}
