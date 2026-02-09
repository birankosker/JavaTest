package Homework;

public class Homework8 {
//1. Write a program using while loop that calculates 
//the sum of the even numbers between 0 and 10.

	public static void main(String[] args) {
		
		int x = 10;
		int sum = 0;
		while(x > 0) {
			
			if(x % 2 == 0) {
				sum = sum + x;
			
			}
				
			x--;
		}
		
		System.out.println("the sum is " + sum);
	
	}

}
