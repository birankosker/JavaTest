package com.neotech.lesson05;


public class NestedIF {

	public static void main(String[] args) {

		boolean isSchoolday = true;
		boolean isMorning = true;
		
		if (isMorning) {
			System.out.println("Good Morning");
			
			if(isSchoolday) {
				System.out.println("you have to be at school");
				
			} else {
				System.out.println("you should be home");
			}
			
		} else {
			System.out.println("Good Afternoon");
		}
		
		
	}

}
