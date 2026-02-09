package com.neotech.lessonreview05;

public class TestBora {

	public static void main(String[] args) {

		Bora b = new Bora();
		
		b.addAnyNumbers();
		b.addMyNumbers(6, 7);
		
		int res = b.addAnyNumberAndGiveMeTheResult();
		System.out.println("the result was: " + res);
		
		int res2 = b.addMyNumberAndGiveMeTheResult(6, 7);
		
		if(res2 == 13) {
			System.out.println("good job Bora!");
		} else {
			System.out.println(" I stil love u");
		}
	}

}
