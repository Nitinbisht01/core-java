package com.inputoutput;

import java.io.*;


public class ViewCustomer {
	public static void main(String[] args) {
		BufferedReader br=null;
		try {
			 
			
			br=new BufferedReader(new FileReader("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\Customerdata.txt"));
			
			String data="";
			
			while((data=br.readLine())!=null){
				System.out.println(data);
			}
			
		}
		catch(IOException ie){
			ie.printStackTrace();
		}
		
		finally {
			try {
				if(br!=null) {
					br.close();
				}
			}
			catch(IOException ie){
				ie.printStackTrace();
				
			}
			
		}
	}

}
