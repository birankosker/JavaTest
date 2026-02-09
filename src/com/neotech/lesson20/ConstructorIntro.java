package com.neotech.lesson20;

public class ConstructorIntro {
    //lets create some properties
	String name;
	int age;
	
	// how can we create a constructor
	//1.constructor method should have the class name
	//2.constructor method can not have return type
	//3.constructor method may or may not have arguments
	//4.constructor method can not be static
	
	//my default constructor : no arguments
	ConstructorIntro(){
		System.out.println("i am the default constructor");
	}
	
	public static void main(String[] args) {
		ConstructorIntro obj1 = new ConstructorIntro();
		
		System.out.println(obj1.name);
		System.out.println(obj1.age);
		
		obj1.name = "Bahar";
		obj1.age = 25;
		
		System.out.println(obj1.name);
		System.out.println(obj1.age);

		ConstructorIntro obj2 = new ConstructorIntro();
		
		
		
		
	}

}
