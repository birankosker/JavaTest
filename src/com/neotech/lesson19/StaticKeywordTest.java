package com.neotech.lesson19;

public class StaticKeywordTest {

	public static void main(String[] args) {

		StaticKeyword.touchscreen = true;
		
		//creating local variable
		boolean touchscreen = false;
		
		touchscreen = true;
		
		
		StaticKeyword.brand = "Iphone";
		
		StaticKeyword iphone1 = new StaticKeyword();
		
		iphone1.color = "red";
		iphone1.memory = 128;
		
		iphone1.displaySpecificInfo();
		
		
		
	}

}
