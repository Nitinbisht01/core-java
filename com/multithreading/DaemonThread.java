package com.multithreading;

public class DaemonThread extends Thread
{
	public void run() {
		
		for(int i=1;i<=50;i++) {
			System.out.println(i);
			System.out.println(Thread.currentThread().getName());
			try {
				sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	
	
	public static void main(String[] args) {
		
		DaemonThread daemon=new DaemonThread();
		daemon.setName("DaemonThread");
		daemon.setDaemon(true);
		
		//set is daemon before start
		
		daemon.start();//run method will be intiated
		System.out.println("---------------------Main thread--------------------------  ");
		for(int i=1;i<=200;i++) {
			System.out.println(i+Thread.currentThread().getName());
			try {
				sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	

}
