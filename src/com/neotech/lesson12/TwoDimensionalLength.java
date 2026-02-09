package com.neotech.lesson12;

public class TwoDimensionalLength {

	public static void main(String[] args) {

		String[][] months = {
				{"December","January","February"},
				{"March", "April","May"},
				{"June","July","August"},
				{"September", "October","November"}
		};
		
		//lets get the number of rows
		int rows = months.length;
		System.out.println("rows: " + rows);
		
		int colunmsInFirstRow = months[0].length;
		System.out.println("first row has " + colunmsInFirstRow + " elements");
	}
	

}
