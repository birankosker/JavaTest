package com.neotech.lessonreview05;

public class MethodWithReturn {
	
	public static void main(String[] args) {
		String name = "Chris";
		int numOfChars = name.length();
		System.out.println("The length of the string is: " + numOfChars);
		
		System.out.println("----------");
		
		MethodWithReturn m = new MethodWithReturn();
		boolean res = m.isOdd(8);
		System.out.println("Is 8 odd?" + res);
	}
	
	boolean isOdd(int num) {
		boolean result;
		
		if(num % 2 == 1) {
			result = true;
		} else {
			result = false;
			
		}
		return result;
		
	}

}
