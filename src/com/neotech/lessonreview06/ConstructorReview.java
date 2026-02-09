package com.neotech.lessonreview06;

public class ConstructorReview {

	//instance variables
	public String name;
	int age;
	protected int weight;
	private char gender;
	
	public ConstructorReview() {
		
	}
	
	public ConstructorReview(String pName, int pAge) {
		name = pName;
		age = pAge;
				
	}
	
	
	public void displayInfo() {
		System.out.println("Name: " + name + " age: " + age + " weight: " + weight);
	}
}

