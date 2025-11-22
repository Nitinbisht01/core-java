package com.customException;

public class Ludo {
	public static void main(String[] args)
	{
		DiceGame dc=new DiceGame();
		try {
			dc.inputNumber(9);
		} catch (NumberGreaterThanSixException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
