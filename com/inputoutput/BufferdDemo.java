package com.inputoutput;
import java.io.*;
public class BufferdDemo {

	public static void main(String[] args) {
		
		BufferedReader br=null;
		try {
			//public Buffered Reader (Reader r)
			//Give me the object of reader class but reader is abstract class
			//so we use refrence to refer for child class
			//and directly use childs constructor to point toward  child class 
			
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
