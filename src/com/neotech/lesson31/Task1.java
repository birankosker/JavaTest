package com.neotech.lesson31;

import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class Task1 {

	public static void main(String[] args) {

		String[] cities = {"Paris", "London", "Tirana","Washington DC"};
		
		Map<String, Integer> map = new TreeMap<>();
		
		for(String city : cities) {
			map.put(city, city.length());
		}
		
		System.out.println(map);
		
		Iterator<Entry<String, Integer>> it = map.entrySet().iterator();
		
		while(it.hasNext()) {
			Entry<String, Integer> entry = it.next();
			
			if(entry.getValue()>7) {
				it.remove();
			}
		}
		
		System.out.println(map);
	}

}
