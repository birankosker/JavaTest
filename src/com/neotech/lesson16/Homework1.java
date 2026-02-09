package com.neotech.lesson16;

import java.util.Scanner;

public class Homework1 {

	String createEmail(String firstName, String lastName, String emailType) {
		
		String email = firstName + lastName + "@" + emailType + ".com";
		
		return email;
	}
	
	public static void main(String[] args) {
		
		Homework1 hw = new Homework1();
		
		String myEmail = hw.createEmail("sabah", "bushaj", "gmail");
		System.out.println("My email: " + myEmail);
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter your first name: ");
		String name = scan.next();
		
		System.out.println("Enter your last name: ");
		String lastName = scan.next();
		
		System.out.println("Enter your email type: ");
		String emailType = scan.next();
		
		String fullEmail = hw.createEmail(name, lastName, emailType);
		System.out.println("your email is: " + fullEmail);
		
	}
	
}
