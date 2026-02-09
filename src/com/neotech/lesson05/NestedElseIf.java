package com.neotech.lesson05;

public class NestedElseIf {

	public static void main(String[] args) {

		boolean isQuizTaken = true;
		byte score = 85;
		
		if (isQuizTaken) {
			
			if (score >= 90) {
				System.out.println("A, great job!");
			} else if(score >= 80) {
				System.out.println("B, well done");
			} else if(score >= 70) {
				System.out.println("C, you passed");
			} else { 
				System.out.println("E, You failed");
			}
			
		} else {
			System.out.println("you didnt do the quiz, so you failed");
			
		}
		
		
		
	}

}
