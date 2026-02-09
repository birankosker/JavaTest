package Homework;

import java.util.Scanner;

public class Homework903 {
//Create a program that will be asking the user to apply for a credit card 10 times
//As soon you get a "yes" from the user program should stop asking
	
	
	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);
		
		String answer;
		
		
		
		for(int i = 1; i <= 10; i++) {
			System.out.println("You wanna apply for a credit card? ");
			answer = input.next();
			
			if(answer.equals("yes")) {
				break;
			}
			
		}
				
		System.out.println("Great thank you for saying yes!");
	}

}
