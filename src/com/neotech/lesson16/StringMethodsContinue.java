package com.neotech.lesson16;

public class StringMethodsContinue {

	public static void main(String[] args) {

		String sentence = "We love String Methods!";
		
		boolean response = sentence.contains("love");
		System.out.println(response);
		
		System.out.println(sentence.toLowerCase().contains("string"));
		
		String s1 = "wednesday";
		String s2 = "Wednesday";
		String s3 = new String("Wednesday");
		
		boolean equals =  s1.equals(s2);
		System.out.println(equals);
		System.out.println(s2.equals(s3));
		
		boolean equalsIgnoreCase = s1.equalsIgnoreCase(s2);
		
		
	}

}
