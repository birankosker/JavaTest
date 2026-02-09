package com.neotech.lesson14;

public class CarShop {

	public static void main(String[] args) {
		//create a car objecy
		Car car1 = new Car(); //instantiating
		
		car1.make = "Honda";
		car1.model = "Civic";
		car1.color = "White";
		car1.speed = 120;
		car1.year = 2025;
		
		 System.out.println(car1.make + " " + car1.model);
		 
		 car1.drive();
		 car1.stop();
		 
		 Car car2 = new Car();
		 car2.color = "Red";
		 car2.make = "BMW";
		 car2.model = "535i";
		 car2.speed = 150;
		 car2.year = 2022;
		 
		 car2.drive();
		 car2.stop();
		 
		 

	}

}
