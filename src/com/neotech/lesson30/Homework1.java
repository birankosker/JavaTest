package com.neotech.lesson30;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Homework1 {

	public static void main(String[] args) {

		Map<String, Integer> car = new LinkedHashMap<>();
		
		car.put("BMW", 2);
		car.put("Mercedes", 3);
		car.put("Audi", 3);
		car.put("Ferrari", 1);
		
		System.out.println(car.size());
		car.replace("Audi", 5);
		System.out.println(car);
		car.put("Mazda", 4);
		System.out.println(car.containsKey("Honda"));
		car.remove("Mercedes");
		
		Set<String> keys = car.keySet();
		for(String key : keys) {
			car.get(key);
		}
		System.out.println(keys);
	}

}
