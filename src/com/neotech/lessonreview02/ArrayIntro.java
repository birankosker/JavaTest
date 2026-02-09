package com.neotech.lessonreview02;

public class ArrayIntro {

	public static void main(String[] args) {
		
		String[] animals = {"dog", "cat", "fish"};
		
		for(int i = 0; i <animals.length; i++) {
			System.out.print(animals[i] + " ");
		}
         System.out.println();
         
         //Enhanced for loop
         for(String element : animals) {
        	System.out.print(element + " "); 
         }
	}

}
