package com.neotech.lesson09;

import java.util.Scanner;

public class DoWhile {

	public static void main(String[] args) {
		
		// ask user to guess your  lucky number
		
		int luckyNumber = 13;
		
		Scanner input = new Scanner(System.in);
		int usersGuess;
		
		do {
			System.out.println("Guess my luck number: ");
			usersGuess = input.nextInt();
		} while(usersGuess != luckyNumber);
		
		System.out.println("you got it!");
		
		input.close();
		

	}

}
