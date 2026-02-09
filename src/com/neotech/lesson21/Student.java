package com.neotech.lesson21;

public class Student {

	String name, address;
	
	Student(){
		
	}
		
	Student(String name,String address){
		this.name = name;
		this.address = address;
			
}
		
	public void displayInfo() {
		System.out.println(name + " " + address);
 }
	
	public static void main(String[] args) {
		
		Student s = new Student();
		s.displayInfo();
		
		
		Student s1 = new Student("Biran","Sacramento");
		s1.displayInfo();
	}
}

