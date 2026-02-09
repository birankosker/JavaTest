package com.neotech.lesson04;

public class PrimitiveCasting {

	public static void main(String[] args) {

		//sort by size
		// byte -> short -> int -> long -> float -> double
		
		double d1 = 3.5;
		System.out.println(d1);
		
		double d2 = 5; //casting happened (from int to double)
		System.out.println(d2);
		
		//compiler error (i would lose data)
		// int num = 5.5;
		
		
		int num2 = (int) 6.5;
		System.out.println(num2);
		
		byte b1 = (byte) 5250;
		System.out.println(b1);
		
		long L1 = 17L;
		int num4 = (int) L1;
		System.out.println(num4);
		
		// larger container to smaller -> narrowing (java will not do it automatically)
		int num7 = (int) 5.5; // java will not allow this without me specify
		
		int number1 = 500;
		byte number2 = (byte) number1; //narrowing (we lost information)
		System.out.println(number2);
		
		
	}

}
