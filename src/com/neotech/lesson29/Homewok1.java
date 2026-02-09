package com.neotech.lesson29;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Homewok1 {

	public static void main(String[] args) {
		
		Set<String> country = new TreeSet<>();
		country.add("Turkiye");
		country.add("Spain");
		country.add("Albania");
		
		System.out.println(country);
		
		for(String ctr : country) {
			System.out.print(ctr + " ");
		}
		System.out.println();
		
		Iterator<String> it = country.iterator();
		
		while(it.hasNext()) {
			System.out.print(it.next() + " ");
		}
	}
}
