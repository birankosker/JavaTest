package com.neotech.lesson28;

import java.util.ArrayList;

public class Homework {
	
	
	public static void main(String[] args) {
		
		
		ArrayList<String> names = new ArrayList<>();
		//in arrays: names[0] = "Biran";
		names.add("Biran");
		names.add("Kim");
		names.add("maya");
		names.add(0,"Ciara");
		
		System.out.println(names.isEmpty());
		System.out.println(names.contains("biran"));
		System.out.println(names.size());
		System.out.println(names);
		
		for(String name : names) {
			System.out.print(name + " ");
		}
		
	}
}

