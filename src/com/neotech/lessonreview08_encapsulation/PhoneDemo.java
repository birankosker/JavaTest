package com.neotech.lessonreview08_encapsulation;

public class PhoneDemo {

	public static void main(String[] args) {

		Phone p = new Phone("S123", "Apple", "pas123");
		p.displayInfo();
		
		String serial = p.getserialNumber();
		System.out.println("the serial number is " + serial);
		
		p.setSerialNumber("S431");
		p.displayInfo();
		
	}

}
