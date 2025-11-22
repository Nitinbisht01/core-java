package com.multithreading;

public class ThreadDemo 
{
	public static void main(String[] args) {
		System.out.println("hello java");
		
		Thread t=Thread.currentThread();
		String name=t.getName();
		int prior=t.getPriority();
		System.out.println(prior);
		System.out.println("thread main that is calling main method "+name);
		System.out.println(Thread.MAX_PRIORITY);
		System.out.println(Thread.MIN_PRIORITY);
		System.out.println(Thread.NORM_PRIORITY);
	}
	

}
