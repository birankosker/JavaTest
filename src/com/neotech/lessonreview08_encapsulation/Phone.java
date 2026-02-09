package com.neotech.lessonreview08_encapsulation;

public class Phone {
	private String serialNumber;
	private String brand;
	private String password;
	
	public Phone(String serialNumber, String brand, String password) {
		this.serialNumber = serialNumber;
		this.brand = brand;
		this.password = password;
		
		
	}
	public void displayInfo() {
		System.out.println("this is a " + brand + " phone with serial number " + serialNumber );
	}
	
	//getters and setters
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getPassword() {
		return password;
	}
	public String getserialNumber() {
		return serialNumber;
		
	}
	public void setSerialNumber(String newSerialNumber) {
		this.serialNumber = newSerialNumber;
	}
	
	
	

}
