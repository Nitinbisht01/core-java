package com.customException;

public class BankDemo {
public static void main(String[] args) {
	try {
		BankAccount b=new BankAccount("274737474", "Mausa", 1000);
		
		b.withDraw(100);
		
	} catch (InsufficientBalanceException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
