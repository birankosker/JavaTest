package com.neotech.lesson29;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetFamily {

	public static void main(String[] args) {

		//hashset= no duplicates, allows null, no insertion order
		Set<String> veggies = new HashSet<>();
		veggies.add("onion");
		veggies.add("cucumber");
		veggies.add(null);
		
		System.out.println(veggies);
		
		//linkedhashset = maints the insertion order, the rest is the same with hashset
		Set<String> fruits = new LinkedHashSet<>();
		fruits.add("apple");
		fruits.add("banana");
		fruits.add("orange");
		fruits.add(null);
		
		System.out.println(fruits);
		
		
		//TreeSet= no duplicates, does not allow null, sorts in DESC order
		Set<String> food = new TreeSet<>();
		food.add("soup");
		food.add("salad");
		food.add("pizza");
		
		System.out.println(food);
		
	}

}
