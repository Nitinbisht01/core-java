package com.customException;

public class BankAccount {
	private String accountNumber;
	private String accountHolder;
	private double balance;
	public BankAccount(String accountNumber, String accountHolder, double balance)throws InsufficientBalanceException {
		
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
	}
	public void  withDraw(double amount) throws InsufficientBalanceException
	{
		if(amount>balance)
		  throw new InsufficientBalanceException();
		else
			System.out.println(balance-amount);
			
		  
		
	}
	
}
