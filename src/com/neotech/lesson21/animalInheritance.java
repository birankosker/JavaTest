package com.neotech.lesson21;

public class animalInheritance {

	String name, color;
	int age, weight;
	
	public void eat() {
		System.out.println("all animals eat");
	}
	
	public void sleep() {
		System.out.println("all animals sleep");
	}
	
	public void displayInfo() {
		System.out.println(name + " " + color + " " + age + " " + weight);
	}
}
