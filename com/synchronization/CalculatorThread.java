package com.synchronization;



public class CalculatorThread extends Thread{
	private MultiplicationTable table;
	private int number;
	
	public CalculatorThread(int number,MultiplicationTable table) {
		this.number=number;
		this.table=table;
	}
	public void run() {
		table.printTable(number);
	}

}
