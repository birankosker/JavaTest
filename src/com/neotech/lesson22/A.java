package com.neotech.lesson22;

public class A {

	String name = "A";
	String lastName = "Test";
	
	void method() {
		System.out.println("this is a method in class A");
		System.out.println(name);
		System.out.println(this.name);
	}
}

class B extends A {
	
	String name = "B";
	
	void method() {
		System.out.println("this is a method in class B");
		System.out.println(name);
		System.out.println(super.name); //prints A name
		super.method();
		
	}
	
	
}

class C extends B {
	String name = "C";
	
	void method() {
		System.out.println("This is a method in class C");
		System.out.println(name); // C
		System.out.println(super.name);//B
	}
}



