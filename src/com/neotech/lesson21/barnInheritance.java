package com.neotech.lesson21;

public class barnInheritance {

	public static void main(String[] args) {

		animalInheritance a1 = new animalInheritance();
		a1.name = "Pinky";
		a1.color = "pink";
		a1.age = 2;
		a1.weight = 7;
		
		a1.eat();
		a1.sleep();
		a1.displayInfo();
		
		dogInheritance d1 = new dogInheritance();
		
		d1.name = "Kuki";
		a1.color = "brown";
		a1.age = 13;
		a1.weight = 13;
		d1.breed = "jack russell";
	}

}
