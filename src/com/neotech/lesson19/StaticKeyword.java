package com.neotech.lesson19;

public class StaticKeyword {

	//A class of iphones
	
	//instance variable
	String color;
	int memory;
	
	//because this class is for iphones
	static String brand;
	static boolean touchscreen;
	
	//instance method
	void displaySpecificInfo() {
		System.out.println("we build an " + brand + "with" + memory + " GB and " + color);
	}
	//this is static method
	// we cannot reference instance variable in a static method
//	static void displaySpecificInfo2() {
//		System.out.println("we build an " + brand + "with" + memory + " GB and " + color);
//	}
	
	
}
