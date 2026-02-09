package com.neotech.lessonreview08_abstraction;

public class World {
	
	public static void main(String[] args) {
		
		// We can not create an object from abstract class
		//Human h1 = new Human("Brenda");
		
		Human a1 = new Albanian("Ylli"); //upcasting
		a1.talk();
		a1.sleep();
		//a1.albanianDance();
		
	}

}
