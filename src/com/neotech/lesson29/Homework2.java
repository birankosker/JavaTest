package com.neotech.lesson29;
//Create a Set of cities in 
//which you want to make sure that insertion
//order is maintained. Using Iterator remove any 
//city that starts with “A”;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class Homework2 {
	
public static void main(String[] args) {
	

	Set<String> cities = new LinkedHashSet<>();
	cities.add("new york");
	cities.add("alabama");
	cities.add("sacramento");
	
	Iterator<String> it = cities.iterator();
	while(it.hasNext()) {
		String c = it.next();
		if(c.startsWith("a")) {
			it.remove();
		}
	}
	System.out.println(cities);
	
	
}
}