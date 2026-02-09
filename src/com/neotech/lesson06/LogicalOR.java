package com.neotech.lesson06;

public class LogicalOR {

	public static void main(String[] args) {

		int score = 90;
		
		if(score < 0 || score > 100) {
			System.out.println("Wrong score");
		
		} else {
			System.out.println("your score is" + score);
		}
		
		
	}

}
