package com.multithreading;

public class CustomThread extends Thread {
	
	public void run() //Overriding run method to define the task of thread
	{
		System.out.println("i am ready to run as i have cpu authorisation");
		
		for (int i=1;i<=20;i++) {
			for(int j=0;j<i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		
		CustomThread ct=new CustomThread();
		ct.setName("PatternThread");
		ct.start();
		
		System.out.println("-------main thread----------");
		
		for(int i=0;i<=5;i++) {
			System.out.println("in main");
		}
	}

	
	
}
