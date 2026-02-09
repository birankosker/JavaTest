package com.neotech.lesson09;

public class SkipNumbers {

	public static void main(String[] args) {

		// print numbers between 1 and 10, skip 3,6, and 9
		
		for(int i=1;i <= 10; i++) {
//			if( i == 3 || i == 6 || i == 9) {
//				continue;
//			}
			
			// 2nd way
			if(i % 3 == 0) {
				continue;
			}
			System.out.print(i + " ");
		}
		
	}

}
