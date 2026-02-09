package com.neotech.lesson19;

public class Employee {
	
	//Access modifiers: public, protected, default, private

	// MUST (asagidakiler)  Optional(access modifier)
	//access modifier    data type     identifier    assignment op    value;
	
	public static String company;
	public String name;
	protected String lastName;
	double salary; //if there is no access modifier, then its default
	private int ssn;
	
	//Formula:
	//access modifier    returnType    methodName 
	
	public void method1() {
		System.out.println("i am a public method");
	}
	
	protected void method2() {
		System.out.println("i am a protected method");
	}
	
	void method3() {
		System.out.println("I am a default method");
	}
	
	private void method4() {
		System.out.println("i am a private method");
	}
	
	public static void main(String[] args) {
		
		//I want to create an object of the Employee class
		//and try to access its elements from here
		
		company = "NeoTech"; //within the same class, did not need the Class name
		
		Employee emp = new Employee();
		emp.name = "john";
		emp.lastName = "doe";
		emp.salary = 55.5;
		emp.ssn = 12345;
		
		// within the same class, we can access all types of elements
		// public, protected, default or private
		
		emp.method1();
		emp.method2();
		emp.method3();
		emp.method4();
		
		
	}
	
	
	
	
	
	
}
