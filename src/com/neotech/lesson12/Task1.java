package com.neotech.lesson12;

public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = { 10, 15, 20, 25, 30 };
		// 1st way

		int sum = 0;
		for (int i = 0; i < numbers.length; i++) {
			sum += numbers[i];
		}
		System.out.println("sum is " + sum);

		// 2nd way
		int sum2 = 0;
		for (int number : numbers) {
			sum2 += number;
		}
		System.out.println("sum is " + sum2);

		// 3rd way
		int sum3 = 0;
		int i = 0;
		while (i < numbers.length) {
			sum3 += numbers[i];
			i++;

		}
		System.out.println("sum is " + sum3);
	}

}
