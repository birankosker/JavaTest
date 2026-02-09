package com.neotech.lesson30;

import java.util.ArrayList;
import java.util.HashMap;

public class MapIntro {

	public static void main(String[] args) {
		
		ArrayList<String> names = new ArrayList<>();
		
		names.add("Biran");
		names.add("Kim");
		names.add("Volkan");
		
		HashMap<Integer, String> map = new HashMap<>();
		
		map.put(0, "Biran");
		map.put(1, "Kim");
		map.put(2, "Volkan");
		
		System.out.println(map);
		
		map.put(2, "Ozyy");
		System.out.println(map); //it will replace update
		
		//check if map is empty
		System.out.println(map.isEmpty());
		
		//get the size of the map object
		System.out.println(map.size());
		
		//get a value from the map
		String value1 = map.get(1);
		System.out.println(value1);
		
		//to replace an item
		map.replace(2, "Mercedes");
		System.out.println(map);
		
		map.remove(2);
		System.out.println(map);
		
		System.out.println(map.containsKey(1));
		
	}
}
