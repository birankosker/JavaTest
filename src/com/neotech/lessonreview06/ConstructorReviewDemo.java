package com.neotech.lessonreview06;

public class ConstructorReviewDemo {

	public static void main(String[] args) {
		
		//1st way, using the consturctor with NO parameters
		ConstructorReview p1 = new ConstructorReview();
		p1.displayInfo();
		
		p1.name = "maya";
		p1.age = 25;
		p1.weight = 100;
		
		p1.displayInfo();
		
		//2nd way, using the constructor with  parameters
		ConstructorReview p2 = new ConstructorReview("Ciara", 24);
		p2.displayInfo();

	}
}
