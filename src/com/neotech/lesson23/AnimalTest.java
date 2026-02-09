package com.neotech.lesson23;

public class AnimalTest {

	public static void main(String[] args) {

		Animal obj1 = new Animal();
		obj1.eat();
		obj1.sleep();
		
		Animal obj2 = new Tiger(); //upcasting
		obj2.eat();
		obj2.sleep();
	
		Tiger obj3 = (Tiger)obj2; //downcasting
		obj3.eat();
		obj3.sleep();
		obj3.run(); 
	}

}
