package com.neotech.lesson12;

public class RetrieveElements {

	public static void main(String[] args) {

		char[] grades = {'A', 'B', 'C', 'D', 'E'};
		
		// lets print the values of the array
		
		
		for(int i = 0; i < grades.length; i++) {
			System.out.print(grades[i] + ",");
		}
		System.out.println();
		
		//2nd way
		
		for(char grade: grades) {
			System.out.print(grade + ",");
		}
		System.out.println();
		
		String[] fruits = {"apple", "orange", "banana", "mango", "plum", "cherry"};
		
		for(int i = 0; i < fruits.length; i++) {
			String fruit = fruits[i];
			
		if(fruit.equals("mango")) {
			System.out.println(fruit + "is my fav");
		} else {
			System.out.println(fruit);
		}
		
	}
		// 2nd way -enhanced
		for(String fruit : fruits) {
			if(fruit.equals("mango")) {
				System.out.println(fruit + "is my fav");
			} else {
				System.out.println(fruit);
		}
		
		
	}
	}
}
