package com.neotech.lesson29;
import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) {

		HashSet<String> breakfast = new HashSet<>();
		
		breakfast.add("eggs");
		breakfast.add("olives");
		breakfast.add("coffee");
		breakfast.add("tea");
		
		
		System.out.println(breakfast.add("chocolate"));
		
		breakfast.add(null);
		System.out.println(breakfast);
		
		for(String item : breakfast) {
			System.out.print(item + " ");
		}
		System.out.println();
		
		Iterator<String> it = breakfast.iterator();
		
		while(it.hasNext()) {
			System.out.print(it.next() + " ");
		}
		
	}

}
