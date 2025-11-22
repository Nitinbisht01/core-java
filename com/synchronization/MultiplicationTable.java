package com.synchronization;

public class MultiplicationTable {

	public synchronized void printTable(int num)
	{
		Thread t=Thread.currentThread();
		for(int i=1;i<=10;i++) {
			System.out.println(num+" *"+i+"="+num*i);
		}
	}
}
