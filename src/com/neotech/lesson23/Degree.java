package com.neotech.lesson23;

public class Degree {

	void getPrerequisite() {
		System.out.println("to get a degree you need high school diploma");
	}
	
}

class Bachelors extends Degree{
	
}

class Masters extends Degree{
	
	void getPrerequisite() {
		System.out.println("to get a degree you need Bachelors");
	}
}