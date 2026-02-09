package com.neotech.lesson03;

public class Homework {

	public static void main(String[] args) {
       /*1. Write a java program to display the area and perimeter
       of a circle that has a radius of 5. Use pi = 3.

      Area = pi * radius * radius
      Perimeter = 2 * pi * radius

       2. Write a java program that converts mile to km and km to miles.
       Use scale 1 mile = 1.609344.
       Print the conversion on the console.
       For example: 10 miles is 16.09344 kilometers
       */
		
		double scale = 1.609344;
		
		//convert miles to km
		double mile = 5;
		double km = mile * scale;
		
		System.out.println(mile + " mile is " + km + " kilometers");
		
		// convert km to miles
		km = 60;
		mile = km / scale;
		
		System.out.println(km + " kilometers is " + mile + " miles");
	}

}
