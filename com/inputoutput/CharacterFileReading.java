package com.inputoutput;
import java.io.*;



public class CharacterFileReading {
	
	public static void main(String[] args) {
		
		FileWriter fw=null;//to write into a file
		
		FileReader fr=null;//to read from a file
		
		try {
			
			fw=new FileWriter("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\info.txt");
			
			fw.write("Hello World\n");
			
			fw.write("How are you\n ");
			fw.write("How are you\n ");
			fw.write("How are you\n ");
			fw.write("How are you\n ");
			fw.write("How are you\n ");
			fw.write("How are you\n ");
			
			System.out.println("TEXT WRITTEN");
			fw.close();
			
			fr=new FileReader("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\info.txt");
			
			int data=0;
			while((data=fr.read())!=-1) {
			char ch=(char)data;
			System.out.print(ch);
			
			}
		} catch (IOException ie) {
			
			ie.printStackTrace();
			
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
			if(fr!=null)
				try {
					fr.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}
	}

}
