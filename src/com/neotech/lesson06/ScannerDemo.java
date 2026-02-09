package com.neotech.lesson06;

import java.util.Scanner;

public class ScannerDemo {

	public static void main(String[] args) {

		
		
		//to fetch the user input
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter your name:");
		
		String name = input.next();
		System.out.println("Your name is " + name);
		
		System.out.println("how old are you?");
		int age = input.nextInt();
		
		System.out.println("What is your salary");
		double salary = input.nextDouble();
		System.out.println("your salary is " + salary);
		
		System.out.println("are you happy?");
		boolean happy = input.nextBoolean();
		System.out.println("Happy: " + happy);
		
		System.out.println("what is your full name?");
		String fullname = input.next() + " " + input.next();
		
		
		input.close();
	}

}
