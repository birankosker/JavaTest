package com.neotech.lesson25;

public  class PhoneTest {

	public static void main(String[] args) {

		//an abstract class is an unfinished/unimplemented class
		//can i create an object of an unfinished class? noo
		// Phone p = new Phone(); // cannot
		
		//upcasting
		Phone iphone = new iPhone();
		
		iphone.call(); //overriding
		iphone.text(); //inherited
		iphone.takePicture(); //implemented in the child class
		iphone.playMusic(); //implemented in the child class
		
		
		
		Phone samsung = new Samsung();
		
		samsung.call();
		samsung.text();
		samsung.takePicture();
		samsung.playMusic();
		
	}

}
