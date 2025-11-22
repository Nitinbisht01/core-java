package com.multithreading;

public class ThreadJoin implements Runnable
{

	public static void main(String[] args) throws InterruptedException {
		Thread numberThread=new Thread(new ThreadJoin(),"number");
		numberThread.start();
		numberThread.join();
		// it will not release the CPU until its task is completed
		System.out.println(numberThread.isAlive());
		Thread alphaThread = new Thread(new ThreadJoin(),"alpha");
		alphaThread.start();
	}
	@Override
	public void run() {
		// TODO Auto-generated method stub
		Thread t=Thread.currentThread();
		if(t.getName().equals("number")) {
			for(int i=1;i<100;i++)
			{
				System.out.println(i);
				
			}
		}
		if(t.getName().equals("alpha")) {
			for(int i=65;i<75;i++)
			{
				System.out.println((char)i);
				
			}
		}
	}

}
