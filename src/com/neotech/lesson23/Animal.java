package com.neotech.lesson23;

public class Animal {

	public void eat() {
		System.out.println("all animals eat");
	}
	
	public void sleep() {
		System.out.println("all animals sleep");
	}
}

class Tiger extends Animal{
	public void run() {
		System.out.println("tigers run");
	}
	
	public void eat() {
		System.out.println("tigers eat meat"); //overriding
	}
	
}
