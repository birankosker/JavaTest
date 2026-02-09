package com.neotech.lesson25;

public class DrivableTest {

	public static void main(String[] args) {
		
		//we can not instantiate an interface. there is no implementation on it!
		
		//Drivable d1 = new Drivable();
		
		Drivable d2 = new Cars(); //upcasting

		d2.drive();
		
		Vehicles v1 = new Cars();
		v1.start();
		v1.stop();
		
		Cars c1 = new Cars();
		c1.start();
		c1.drive();
		c1.stop();
		
	}

}
