package com.neotech.lesson12;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[][] numbers =new int[2][4]; //2rows and 4columns
		
		//lets initalize the elements of the first row
		numbers[0][0] = 3;
		numbers[0][1] = 5;
		numbers[0][2] = 7;
		numbers[0][3] = 2;
		
		// 3 5 7 2
		// 0 0 0 0
		
		System.out.println(numbers[0][3]);
		
		int[][] numbers2 = {
				
				{1,2,3},
				{4,5,6},
				{7,8,9}
		};
		System.out.println(numbers2[1][2]);
	}

}
