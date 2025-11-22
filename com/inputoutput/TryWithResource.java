package com.inputoutput;
import java.io.*;
public class TryWithResource {
public static void main(String[] args) {
	try(BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw=new BufferedWriter(new FileWriter("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\bookinfo.txt"));
			
			)//try with resources
	{
		System.out.println("Enter Book Name");
		String name=br.readLine();
		System.out.println("Enter the name of author");
		String author=br.readLine();
		
		bw.write(name);
		bw.newLine();
		bw.write(author);
		System.out.println("book Details");
	}
	catch(IOException ie)
	{
		ie.printStackTrace();
	}
	
}
}
