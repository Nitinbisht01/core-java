package com.customException;

public class InsufficientBalanceException extends Exception {

	public String getMessage(){
		return "Withdrawl Failed : Insufficient balance";
		
	}
}
