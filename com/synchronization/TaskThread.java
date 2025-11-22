package com.synchronization;

public class TaskThread implements Runnable {
	private PrinterResource printer;
	
	public TaskThread(PrinterResource printer) {
		// TODO Auto-generated constructor stub
		this.printer=printer;
	}

	public void run()
	{
		Thread t=Thread.currentThread();
		if(t.getName().equals("Hod")) {
			printer.printDocument(4, "Notice");
		}
		if(t.getName().equals("lab admin")) {
			printer.printDocument(10, "Assignment");
		}
		
		
	}
	
	public static void main(String[] args) {
		PrinterResource pr=new PrinterResource();
		TaskThread t1=new TaskThread(pr);
		Thread hodThread=new Thread(t1);
		hodThread.setName("Hod");
		hodThread.start();
		Thread LabThread=new Thread(t1);
		LabThread.setName("lab admin");
		LabThread.start();
	}

}
