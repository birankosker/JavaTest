package com.neotech.lesson17;

public class Homework2 {

	public static void main(String[] args) {

		String str = "Hello%$. ever%!yone";
		
		//regular expression 
		String noSpecialChar = str.replaceAll("[^a-zA-Z]", "");	//^ means NOT
		System.out.println(noSpecialChar);
	}

}
