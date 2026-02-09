package com.neotech.lesson28;

import java.util.ArrayList;
import java.util.Iterator;

public class Task1 {

	public static void main(String[] args) {
		
		
		ArrayList<String> words = new ArrayList();
		
		words.add("coffe");
		words.add("tea");
		words.add(0,"milk");
		words.add("soda");
		words.add("juice");
		
		System.out.println(words);
		
		//when removing we use iterator!!
		//when we are looping in collection, that means we are using it
/*		for(String el : words) {
			if(el.endsWith("e")) {
				words.remove(el);
			}
		}
		System.out.println(words);
*/		
		
		//declare iterator
		Iterator<String> it = words.iterator();
		
		//use hasNext() to check if there is a next element to go to
		while(it.hasNext()) {
			String word = it.next();
			
			if(word.endsWith("e")) {
				it.remove();
			}
		}
		System.out.println(words);
		
		
	}
}
