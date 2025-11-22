package com.customException;

public class DiceGame {

	public void inputNumber(int number)throws NumberGreaterThanSixException
	{
		if(number>6)
			throw new NumberGreaterThanSixException();
	
	else
		System.out.println("move your token");
	}
}
