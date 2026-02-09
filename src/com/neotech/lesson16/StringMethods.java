package com.neotech.lesson16;

public class StringMethods {

	public static void main(String[] args) {

		String name = "sabah";
		
		//2nd way to declare a String
		String name2 = new String ("Eo");
		
		int size = name.length();
		System.out.println("The lenght of the name is: " + size);
		
		
		String city = "New York";
		String lowerCaseCity = city.toLowerCase();
		System.out.println(lowerCaseCity);
		
		System.out.println(city.toUpperCase());
		
		System.out.println(city);
		
		System.out.println("---------------------");
		
		String sentence = "the size of the " + city + " is " + name.length();
		System.out.println(sentence);
		
		String firstName = "Donald";
		String lastName = "Duck";
		
		String fullNameConcat = firstName.concat(lastName);
		System.out.println(fullNameConcat);
		
		String nameWithSpace = firstName.concat(" ").concat(lastName);
		System.out.println(nameWithSpace);
		
		//method chaining example
		
		String methodChaining = 
				firstName.concat(" ")
				.concat(lastName)
				.concat(" ")
				.concat(city);
		
		System.out.println(methodChaining);
		
		//.isEmpty() & .isBlank()
		
		String str = " ";
		System.out.println(str.isEmpty());
		System.out.println(str.isBlank());
		

	}

}
