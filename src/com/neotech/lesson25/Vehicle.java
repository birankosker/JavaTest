package com.neotech.lesson25;

public abstract class Vehicle {

	String color;
	
	Vehicle(String color){
		this.color = color;
	}
	
	public void drive() {
		System.out.println("Vehicle drives");
	}
	
	public void stop() {
		System.out.println("vehicle stops");
	}
	
	public abstract void start();
	public abstract void brake();
	
	
}

abstract class Car extends Vehicle{

	String carType;
	
	Car(String color, String carType) {
		super(color);
		this.carType = carType;
	}
	
	//can i implement any or both of the abstract methods in this class? yes
	//but, i am not required to since this class is abstract too
	public void brake() {
		System.out.println(carType + "have brakes!");
	}
	
	public abstract void carDetails();
}
