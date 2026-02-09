package com.neotech.lesson31;

import java.util.Hashtable;

public class HashTable {

	public static void main(String[] args) {

		Hashtable<Integer, String> ht = new Hashtable<>();
		
		ht.put(2,"Ozzy");
		ht.put(1, "Ciara");
		ht.put(3, "Biran");
		
		System.out.println(ht);
		
		System.out.println("size of my hashtable is: " + ht.size());
		
		//Hastable is synchronized and safe
	}

}
