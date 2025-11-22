package com.inputoutput;
import java.io.*;
public class AreaDemo {
public static void main(String[] args) {
	   BufferedReader br=null;
	   
	   try {
	   br=new BufferedReader(new InputStreamReader(System.in));
       System.out.println("the radius of circle is");  
	   
	   float radius= Float.parseFloat(br.readLine());
	   float area= 3.14f*radius*radius;
	   System.out.println("the area is "+area);
	   }
	   catch(IOException ie) {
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
	   }
}
}
