package com.neotech.lesson24;

public class Student {

	protected void study() {
		System.out.println("student is studying");
	}
	
	public void doHomework() {
		System.out.println("student is doing hw!");
	}
	
}

class NeotechStudent extends Student{
	//overriding
	public void study() {
		System.out.println("neotech student is studying");
	}
	@Override
	public void doHomework() {
		System.out.println("neotech student is doing hw!");
	
}
	public void getJob() {
		System.out.println("neotech student gets a job");
	}
}

class CollegeStudent extends Student{
	@Override
	protected void study() {
		System.out.println("College student is studying");
}
}

class SchoolStudent extends Student{
	@Override
	protected void study() {
		System.out.println("School student is studying");
}
}

	