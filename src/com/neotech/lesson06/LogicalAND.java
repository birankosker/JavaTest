package com.neotech.lesson06;

public class LogicalAND {

	public static void main(String[] args) {

		int number = 55;
		
		if(number >= 1 && number <= 10) {
			System.out.println("it is a small number");
		} else if(number >= 11 && number <= 100) {
			System.out.println("medium number");
		} else if (number >= 101 && number <= 1000) {
			System.out.println("large number");
		} else {
			System.out.println("out of range");
		}
		
		
	}

}
