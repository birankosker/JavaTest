package com.neotech.lesson11;

public class IntroToArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num = 10; //one variable, points to one value
		
		//1st way to create an array
		// array1 --> identifier(name), new keyword datatyple and size

		int[] array1 = new int[5];
		
		//data type (int), [] --> array indicator
		
		// index    0  1  2  3  4
		//array1 = [0, 0, 0, 0, 0]
		
		System.out.println(array1[0]);
		
		//we can assign values to array elements
		array1[0] = 5; //array1 = [5,0,0,0,0]
		System.out.println(array1[0]);
		
		
		//another way to declare the array
		int[] array2;
		
		//when I want to initialize it
		array2 = new int[3];
		
		array2[2] = 8;
		
		//another structure -- less preffered
		String strArray[] = new String[2];
	}

}
