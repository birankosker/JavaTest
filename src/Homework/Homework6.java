package Homework;

import java.util.Scanner;

public class Homework6 {

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);
		
		
		System.out.println("Enter the height in inches");
		double height = input.nextDouble();
		
		if(height < 60) {
			System.out.println("you are short");
		} else if (height >= 60 && height <= 72) {
			System.out.println("you are medium");
		} else {
			System.out.println("you are tall");
		}
		
		
	 }

}
