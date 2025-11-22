package com.serialization;

import java.io.*;

public class WebSeriesReader {
	public static void main(String[] args) {
		ObjectInputStream ois=null;
		try {
			ois=new ObjectInputStream(new FileInputStream("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Writingadta\\Weseries_details.txt"));
			WebSeries w1=(WebSeries)ois.readObject();
			
			System.out.println(w1.getTitle());
			System.out.println(w1.getSeasons());
			System.out.println(w1.getGenre());
			System.out.println(w1.getRating());
			
			
			System.out.println(w1.isOngoing());
		}
		catch(IOException|ClassNotFoundException ie) {
			ie.printStackTrace();
		}
		finally {
			if(ois!=null)
				try {
					ois.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}
	}

}
