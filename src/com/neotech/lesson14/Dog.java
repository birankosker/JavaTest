package com.neotech.lesson14;

public class Dog {
	
	String breed;
	String size;
	String color;
	int age;
	
	void eat() {
		System.out.println(breed + " eats!");
	}
	
	void run() {
		System.out.println(breed + " runs!");
	}
	
	void getInfo() {
		System.out.println("Breed: " + breed);
		System.out.println("Size: " + size);
		System.out.println("Color: " + color);
	}

}
