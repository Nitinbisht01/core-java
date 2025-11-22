package com.synchronization;

public class SynchronizationDemo {

	public static void main(String[] args) {
		MultiplicationTable mt=new MultiplicationTable();
		MobileThread m=new MobileThread(5, mt);
		m.setName("Poco");
		m.start();
		
		System.out.println("__________another Thread______________");
		CalculatorThread c=new CalculatorThread(6, mt);
		c.setName("Calci");
		c.start();
		
	}
}
