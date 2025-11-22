package com.multithreading;

public class EvenOdd extends Thread {

	public void run() {
		Thread t=Thread.currentThread();
		String name=t.getName();
		
		for(int i=0;i<=10;i++)
		{
			if(name.equals("Even")&&(i%2==0)) {
				System.out.println(name+"thread prints"+i);
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				
			}
			
			if(name.equals("Odd")&&(i%2!=0)) {
				System.out.println(name+"thread prints"+i);
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
			
		}
		
	}
	
	public static void main(String[] args) {
		EvenOdd eThread=new EvenOdd();//worker thread
		eThread.setName("Even");
		eThread.start();
		EvenOdd oThread=new EvenOdd();
		oThread.setName("Odd");
		oThread.start();
		
		
	}
}
