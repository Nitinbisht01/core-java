package com.multithreading;

public class RunnableThread implements Runnable{

	public static void main(String[] args) {
RunnableThread rt=new RunnableThread();
		System.out.println("---anotherthread--------");
		Thread t=new Thread(rt);
		t.start();
		
	}
	
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("in run method");
	}
	
	

}
