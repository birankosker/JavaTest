package com.neotech.lesson05;

public class Task1 {
	/*
	 * Write a program
	 * Create a variable day (1-0
	 * For every weekday, print	
	 *     "Today is Monday and we are working!"
	 * For weekend, print
	 * 
	 *    "We are on a break on Weekends!"
	 */
	public static void main(String[] args) {

		byte day = 1;
		
		if ( day == 1) {
			System.out.println("Today is Monday and we are working!");
			
		}
		else if (day == 2) {
			System.out.println("Today is Tuesday and we are working!");
			
		}
		else if (day == 3) {
			System.out.println("Today is Wednesday and we are working!");
			
		}
		else {
			System.out.println("We are on a break");
		}
		
	}

}
