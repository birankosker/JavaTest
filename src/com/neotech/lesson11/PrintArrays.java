package com.neotech.lesson11;

public class PrintArrays {

	public static void main(String[] args) {

		int[] points = { 95, 90, 80, 85, 75, 100, 70 };

		System.out.println(points[0]);
		System.out.println(points[1]);

		for (int i = 0; i < 7; i++) {
			System.out.print(points[i] + " ");
		}

		// OR
		int size = points.length;
		for (int i = 0; i < size; i++) {
			System.out.println(points[i] + " ");
		}
		System.out.println("----------");
		// how can we calculate the sum of all the points in the array?
		int sum = 0;
		for (int i = 0; i < size; i++) {
			sum += points[i];
		}
		System.out.println(" total sum is: " + sum);

	}
}
