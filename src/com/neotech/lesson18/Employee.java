package com.neotech.lesson18;

public class Employee {

	int eId;
	int salary;
	
	static String ceo = "Elion";
	
	void printInfo() {
		System.out.println("eId:" + eId + " salary " + salary + " ceo " + ceo);
		
	}
	
	public static void main(String[] args) {

		Employee brenda = new Employee();
		brenda.eId = 1;
		brenda.salary = 115000;
		brenda.printInfo();
		
		Employee.ceo = "Ahmet";
		brenda.printInfo();
		
		
	}

}
