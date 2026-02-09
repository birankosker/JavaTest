package com.neotech.lesson28;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {

		ArrayList<String> list1 = new ArrayList<>();
		
		list1.add("Biran");
		list1.add("Kim");
		list1.add("ozyy");
		list1.add("maya");
		list1.add(0,"Ciara");
		
		LinkedList<String> list2 = new LinkedList<>();
		list2.add("ozzy");
		list2.add("sabah");
		list2.add("Biran");
		list2.add(0,"Kim");
		
		for(String name : list2) {
			System.out.print(name + " ");
		}
		System.out.println();
		
		Iterator<String> it = list2.iterator();
		
		while(it.hasNext()) {
			System.out.print(it.next() + " ");
		}
	}

}
