package com.synchronization;

public class PrinterResource {

	public synchronized void printDocument(int noOfCopy,String fileName) {
		Thread t=Thread.currentThread();
		
		for(int i=1;i<=noOfCopy;i++)
		{
			System.out.println(fileName+" by "+t.getName()+" Printed "+i);
		}
		
	}
}
