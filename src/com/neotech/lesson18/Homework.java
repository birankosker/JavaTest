package com.neotech.lesson18;

import java.util.Arrays;

public class Homework {
//	Write a program to print out the following conversion:
//	    Today is Tuesday and we have a Java Class!!!  to 
//	    yadoT si yadseuT dna ew evah a avaJ !!!ssalC.
//	    You can use any other string as long as the format is correct.
	public static void main(String[] args) {

		String str = "Today is Tuesday and we have a Java Class!!";
		
		String[] words = str.split(" ");
		System.out.println(Arrays.toString(words));
		
		for(String word: words) {
			for(int i = word.length() - 1; i>=0; i--) {
				char c = word.charAt(i);
				System.out.print(c);
			}
			System.out.print(" ");
		}
		
	}

}
