package com.neotech.lesson20;

public class ConstructorTypes {

	String name;
	int age;

	ConstructorTypes(){
		System.out.println("i am the default constructor");
	}
	
	ConstructorTypes(String str){
		System.out.println("I am the constructor with one string: " + str);
	}
	
	ConstructorTypes(int num){
		System.out.println("I am the constructor with an integer: " + num);
	}
	
	ConstructorTypes(double num){
		System.out.println("I am the constructor with a double: " + num);
	}
	
	ConstructorTypes(String str, int num){
		System.out.println("I am the constructor with sting and integer: " + str + " " + num);
	}
	
	
	
	public static void main(String[] args) {

		ConstructorTypes obj1 = new ConstructorTypes();
		
		ConstructorTypes obj2 = new ConstructorTypes("hello");
		
		ConstructorTypes obj3 = new ConstructorTypes(6);
		
		ConstructorTypes obj4 = new ConstructorTypes(4.5);
		
		ConstructorTypes obj5 = new ConstructorTypes("Biran", 100);
	}

}
