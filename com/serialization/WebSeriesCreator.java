package com.serialization;
import java.io.*;
public class WebSeriesCreator {

	public static void main(String[] args) {
		ObjectOutputStream oos=null;
		WebSeries wb=new WebSeries("Suits", "Suspense", 9, 8.5, false);
		
		try {
			oos=new ObjectOutputStream(new FileOutputStream("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\Weseries_details.txt"));
			oos.writeObject(wb);
			System.out.println("File updated sucessfully");
			
		}
		 catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			if(oos!=null)
				try {
					oos.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

		}
		
	}
}
