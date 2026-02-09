package com.neotech.lesson07;

public class IntroToSwitch {

	public static void main(String[] args) {

		// given the day number, print the day name
		
		int number = 7;
		String day;
		
		
		if (number == 1) {
			//System.out.println("monday");
			day = "monday";
			
		} else if (number == 2) {
			//System.out.println("tuesday");
			day = "tuesday";
		} else if (number == 3) {
			//System.out.println("wednesday");
			day = "wednesday";
		
		} else {
			//System.out.println("invalid number");
			day = "invalid";
			
		}
		System.out.println(number + " represents " + day);
		

		// using the switch-case statement
		
		switch(number) {
		case 1:
			day = "monday";
			break;
		case 2:
			day = "tuesday";
			break;	
		case 3:
			day = "wednesday";
			break;	
		case 4:
			day = "thursday";
			break;	
		default:
			day = "invalid";
		}
		
 }
}
