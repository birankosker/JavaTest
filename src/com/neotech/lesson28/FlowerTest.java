package com.neotech.lesson28;

import java.util.ArrayList;


public class FlowerTest {

	public static void main(String[] args) {

		Flower[] flowerArray = {new Rose("Rose"),
				new Tulip("Tulip"), 
				new Sunflower("Sunflower")};
		
		//can i add more flower objects?
		//no
		
		ArrayList<Flower> flowerList = new ArrayList<>();
		
		flowerList.add(new Rose("Rose"));
		flowerList.add(new Tulip("Tulip"));
		flowerList.add(new Sunflower("Sunflower"));
		
		flowerList.add(flowerArray[1]);
		for(Flower flower : flowerList) {
			flower.bloom();
		}
		}
	
	

	
	
		
		
	}


