package com.neotech.lesson14;

public class Car {
	//What features/properties/attributes does a car have?
	//speed,make,model,color,year: VARIABLES
	
	//What actions does a car do?
	//drive(),stop(),transportPeople(); : METHODS
	
	//Features : VARIABLES
	int speed;
	String make;
	String model;
	String color;
	int year;
	
	//Behaviors : METHODS
	void stop() {
		System.out.println(make + " " + model + " stops");
	}
	
	//void means method returns nothing
	void drive() {
		System.out.println(make + " " + model + " drives");
	}
	
	//class is only the blueprint(structure) that is made of
	//features and behaviors
	
	//object is an instance/example of a class
	
	//how do i create an object from a class?
	// I need the main method
	public static void main(String[] args) {
		int number = 10;
		
		//create a Car object and call it car1
		Car car1 = new Car(); //instantiate
		
		car1.color = "Black";
		car1.make="Toyota";
		car1.model="Corolla";
		car1.speed = 140;
		car1.year=2021;
		
		System.out.println("My car is a " + car1.make + " " + car1.model);
		
		car1.drive();
		car1.stop();
	}

}
