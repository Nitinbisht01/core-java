package com.multithreading;

public class NameThread implements Runnable{

	private Thread t;//has a relationship//it has default null value
	private String name;
	
	public NameThread(String name) {
		this.name=name;
		t=new Thread(this);
		t.setName(name);
		t.start();
	}
	
	public void run() {
		for(int i=0;i<name.length();i++)
		{
			char c =name.charAt(i);
			System.out.println(c);
			try {
				Thread.sleep(1400);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	public static void main(String[] args) {
		NameThread nm=new NameThread("Nitin");
		
		
	}

}
