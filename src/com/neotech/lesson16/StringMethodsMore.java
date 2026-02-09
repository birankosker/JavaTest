package com.neotech.lesson16;

public class StringMethodsMore {

	public static void main(String[] args) {

		String name = "Biran";
		
		char letter = name.charAt(0);
		System.out.println("Letter is: " + letter);
		
		int index = name.indexOf('i');
		System.out.println(index);
		
		String message = "Today was an awesome class!";
		
		String substr = message.substring(5);
		System.out.println(substr);
		
		//this method will get the substring at idex 6 until index 9-1
		// [6, 9[
		String substr2 = message.substring(6, 9);
		System.out.println(substr2);
	}

}
