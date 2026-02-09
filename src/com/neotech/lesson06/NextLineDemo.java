package com.neotech.lesson06;

import java.util.Scanner;

public class NextLineDemo {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter your full name:");
		String fullName = scanner.nextLine(); //grabs the full line
		
		System.out.println("you entered: " + fullName);
		
		scanner.close();
	}

}
