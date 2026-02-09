package com.neotech.lessonreview03;

import java.util.Scanner;

public class Scanner2DArray {

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);
		
		System.out.println("how many rows do you want in the array? ");
		int rows = input.nextInt();
		
		System.out.println("how many columns do you want in the array? ");
		int cols = input.nextInt();
		
		String[][] names = new String[rows][cols];
		
		for(int row = 0; row < rows; row++) {
			for(int col = 0; col<cols; col++) {
				System.out.println("enter a name: ");
				names[row][col] = input.next();
			}
		}
		for(String[] row:names) {
			for(String name :row) {
				System.out.println(name + " ");
			}
			System.out.println();
		}

	}

}
