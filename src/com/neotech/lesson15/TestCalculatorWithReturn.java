package com.neotech.lesson15;

public class TestCalculatorWithReturn {

	public static void main(String[] args) {

		CalculatorWithReturn cal = new CalculatorWithReturn();
		
		int result = cal.add(2, 4);
		System.out.println(result);
		
		//OR
		
		System.out.println(cal.add(3, 7));
	}

}
