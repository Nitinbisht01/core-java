package com.inputoutput;

import java.io.*;

public class ReadPersonData {
	public static void main(String[] args) {
		BufferedReader br=null;
		try {
			br= new BufferedReader(new FileReader("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\personalData.txt"));
			
			String data="";
			while((data=br.readLine())!=null) {
				System.out.println(data);
			}
		    
		
		
		} catch (IOException ie) {
			// TODO Auto-generated catch block
			ie.printStackTrace();
		}
		
		finally {
			if(br!=null) {
				try {
					br.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			System.out.println("finally block executed");
		}
	
}

}
