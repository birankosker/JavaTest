package com.neotech.lesson30;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class OtherMaps {

	public static void main(String[] args) {

		//Treemap:entries will be ordered ASC according to key
		Map<String, Integer> groceries = new TreeMap<>();
		
		groceries.put("Milk", 1);
		groceries.put("Bread", 2);
		groceries.put("Eggs", 12);
		groceries.put("Cookies", 3);
		//groceries.put(null, 4); //treemap doesnt allow nul
		
		System.out.println(groceries);
		
		groceries.remove("Cookies");
		System.out.println(groceries);
		
	//iterate
		Set<String> keys = groceries.keySet();
		for(String key : keys) {
			System.out.println(key + ": " + groceries.get(key));
		}
	}

}
