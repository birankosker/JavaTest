package com.neotech.lessonreview03;

public class MaxIn2DArray {

	public static void main(String[] args) {

		//find the biggest number in a 2D Array
		
		int[] [] b = {
				{-3,4,6},
				{3,5,8},
				{4,12,1}
			
		};
		
		int biggest = b[0][0]; //we dont start with 0
		
		for(int row = 0; row < b.length; row++) {
			for(int col = 0; col<b[row].length; col++) {
				int element = b[row][col];
				
				if(element > biggest) {
					//I found the bigger number
					biggest = element;
				}
			}
		}
		System.out.println("the biggest number is " + biggest);
		
		System.out.println("------------");
		
		int max = b[0][0];
		
		for(int[] row : b) {
			for(int element : row) {
				if(element > max) {
					max = element;
					
				}
			}
			
		} 
		System.out.println("max number is " + max);
	}

}
