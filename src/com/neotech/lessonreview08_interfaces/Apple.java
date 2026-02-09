package com.neotech.lessonreview08_interfaces;

public class Apple extends Fruit implements Peelable, Washable {

	public Apple(String color) {
		super(color);
		
	}

	public void peel() {
		System.out.println("peeling the apple");
	}

	@Override
	public void wash() {
		// TODO Auto-generated method stub
		
	}
	
}
