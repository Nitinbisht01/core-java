package com.multithreading;

public class TaskThread extends Thread {
	public static void main(String[] args) {
		TaskThread addThread=new TaskThread();
		addThread.setName("Adder");
		addThread.start();
		
		TaskThread multiplyThread=new TaskThread();
		multiplyThread.setName("Multiplier");
		multiplyThread.start();
		
		TaskThread divThread=new TaskThread();
		divThread.setName("Divider");
		divThread.start();
	
	}

	
	public void run() {
		Thread t=Thread.currentThread();
		String name=t.getName();
		int sum=0;
		int mul=1;
		
		for(int i=1;i<=5;i++) {
			if(name.equals("Adder")) {
				 
				sum=sum+i;
				System.out.println("the sum is "+sum);
			}
			if(name.equals("Multiplier")) {
				
				mul=mul*i;
				System.out.println("the product is "+mul);
			}
			if(name.equals("Divider")) {
				
				sum=100/i;
				System.out.println("the division is "+sum);
			}
		}
	}
}
