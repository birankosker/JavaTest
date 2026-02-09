package com.neotech.lesson28;

import java.util.ArrayList;

public class ArrayListNonGeneric {

	public static void main(String[] args) {

		ArrayList<Double> numbers = new ArrayList<>();
		
		numbers.add(5.5);
		//numbers.add(6); forced only accept double
		numbers.add(6.5);
		//numbers.add("seven");
		
		numbers.set(0, 8.8);
		numbers.remove(0);
		numbers.remove(6.5);
		
		System.out.println(numbers);
		
		System.out.println("-------");
		
		//non-generic ArrayList
		ArrayList arrayList = new ArrayList();
		
		arrayList.add(1);
		arrayList.add("Ozzy");
		
		
		//generic -> type-safe, defines a type
		//non-generic ->raw
		
	}

}
