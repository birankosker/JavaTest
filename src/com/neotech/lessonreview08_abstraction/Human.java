package com.neotech.lessonreview08_abstraction;

public abstract class Human {
	String name;
	static String planet;
	
	public Human(String name) {
		this.name = name;
	}
	
	public abstract void talk(); //unimplemented method
	
	public void sleep() {
		//implemented method
		System.out.println("every human sleeps the same");
	}

}
