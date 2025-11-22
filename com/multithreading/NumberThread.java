package com.multithreading;

public class NumberThread extends Thread{
	public static void main(String[] args) {
		NumberThread squareThread=new NumberThread();
		squareThread.setName("Square");
		squareThread.start();
		NumberThread cubeThread=new NumberThread();
		cubeThread.setName("Cube");
		cubeThread.start();
		
	}
	
	public void run() {
		Thread t=Thread.currentThread();
		String name=t.getName();
		for(int i=0;i<=5;i++) {
			if(name.equals("Square")) {
				int sq=i*i;
				System.out.println("the Square is "+sq);
			}
			if(name.equals("Cube")) {
				int cube=i*i*i;
				System.out.println("the cube is "+cube);
			}
		}
	}
	

}
