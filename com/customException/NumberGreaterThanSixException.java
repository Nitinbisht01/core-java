package com.customException;

public class NumberGreaterThanSixException extends Exception 
{
	public String getMessage()//throwable class method

	{
		return "number >6";
	}
}
