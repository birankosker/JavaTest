package com.neotech.lesson15;

public class MethodIntro {

	//lets create the greet() method
	void greet() { //method header
		//method body
		System.out.println("hello");
	}
	void greet2(String name) { //method header with parameter
		//method body
		System.out.println("hello " + name);
	}
	
	public static void main(String[] args) {

		MethodIntro obj = new MethodIntro();
		
		obj.greet();
		obj.greet2("Halil"); //Halil is the argument
	}

}
