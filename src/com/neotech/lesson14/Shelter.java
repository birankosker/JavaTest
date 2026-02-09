package com.neotech.lesson14;

public class Shelter {

	public static void main(String[] args) {
		
		Dog dog1 = new Dog();
		Dog dog2 = new Dog();
		
		//set the properties of the dog objects
		dog1.age = 3;
		dog1.breed = "golden";
		dog1.color = "yellow";
		dog1.size = "Small";
		
		dog2.breed = "Beagle";
		dog2.color = "white";
		dog2.size = "medium";
		dog2.age = 3;
		
		//lets call the methods
		dog2.eat();
		dog2.run();
		
		System.out.println("---------");
		
		dog1.run();
		dog1.eat();
		
		System.out.println("-----------");
		
		dog1.getInfo();

	}

}
