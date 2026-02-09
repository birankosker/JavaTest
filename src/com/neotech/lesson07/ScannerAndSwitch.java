package com.neotech.lesson07;

import java.util.Scanner;

public class ScannerAndSwitch {

	public static void main(String[] args) {

		// ask the user to enter his/her country
		// print the language they speak
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter your country:");
		
		String country = input.nextLine();
		
		switch (country) {
		case "Spain":
			System.out.println("you speak spanish");
			break;
		case "Turkiye":
			System.out.println("you speak turkish");
			break;
		case "USA":
			System.out.println("you speak english");
			break;

		default:
			System.out.println("I dont know about this one!");
			break;
		}
	}

}
