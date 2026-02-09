package com.neotech.lesson28;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListIterator {

	public static void main(String[] args) {

		ArrayList<String> candy = new ArrayList<String>();
		
		candy.add("hersheys");
		candy.add("snickers");
		candy.add("albeni");
		
		ArrayList<String> sweets = new ArrayList<String>();
		
		sweets.add("Baklava");
		sweets.add("sutlac");
		sweets.add("sour skittles");
		
		
		//can add all cany items intro the sweets ArrayList?
		sweets.addAll(candy);
		
		//how do i iterate the sweets collection
		// 1 - loops
		//2- iterator
		
		
		Iterator<String> it = sweets.iterator();
		
		while(it.hasNext()) //if there is a next element
		{	
			String element = it.next();
			
			System.out.print(element + " ");
			
			// if i wanted to remove hersheys
			if(element.equals("hersheys")) {
				it.remove();
			}
		}
		System.out.println("--------");
		System.out.println(sweets);
	}

}
