package com.synchronization;



public class MobileThread extends Thread{
	private MultiplicationTable table;
	private int number;
	
	public MobileThread(int number,MultiplicationTable table) {
		this.number=number;
		this.table=table;
	}
	public void run() {
		table.printTable(number);
	}

}
