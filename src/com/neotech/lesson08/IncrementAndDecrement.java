package com.neotech.lesson08;

public class IncrementAndDecrement {

	public static void main(String[] args) {

		int x = 5;
		x = x + 1;
		
		// we can update values with shorthand operators
		
		x += 1; // x = x + 1
		
		x++; //increment --> add one to x
		System.out.println(x);
		
		int y = 10;
		
		y--;
		System.out.println(y);
		System.out.println(y--); //print y first, then decrement
		System.out.println(y);
		
		// Increment (++) --> Pre-increment (++x) it means increment first then do operations
		// Increment (++) --> Post-increment (x++) means perform the operation first, then increment
		
		int z = 10;
		int w = z++;
		
		System.out.println("z = " + z);
		System.out.println("w = " + w);
		
		int var1 = 5;
		int var2;
		
		System.out.println("var1 = " + var1);
		
		var2 = var1--; // post-decrement var1 becomes 4 var2 is 5
	
		
		
	}

}
