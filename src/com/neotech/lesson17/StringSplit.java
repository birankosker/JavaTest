package com.neotech.lesson17;

import java.util.Arrays;

public class StringSplit {

	public static void main(String[] args) {

		String sentence = "today is Saturday and we are learning Java";
		
		String[] result = sentence.split(" ");
		System.out.println(Arrays.toString(result));
		
		for(String word: result) {
			System.out.print(word + "-");
		}
	}

}
