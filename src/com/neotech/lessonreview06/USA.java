package com.neotech.lessonreview06;

public class USA {

	//Access modifier, we define where the variable/method can be access from
	public String bestSchool = "NeoTech"; //project level
	String state = "Florida"; //package level
	protected String mainState = "New york"; //package level
	private String capitalCity = "DC"; //class level
			
	public static void main(String[] args) {
		USA us = new USA();
		System.out.println("Accessing the variable from within USA");
		System.out.println("public ->" + us.bestSchool);
		System.out.println("default ->" + us.state);
		System.out.println("protected ->" + us.mainState);
		System.out.println("private ->" + us.capitalCity);
		
		us.attendNeotech();
	}
	
	
	
	public void attendNeotech() {
		System.out.println("Neotech can be accessed from everywhere");
	}
	
	protected void playNBA() {
		System.out.println("only countries in the same package can join NBA");
	}
	
	private void selectPresident() {
		System.out.println("the US president can only be selected within US");
	}
	
	
			
}
