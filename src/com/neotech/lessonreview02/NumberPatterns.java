package com.neotech.lessonreview02;

public class NumberPatterns {
//1111
//2222
//3333
//4444
	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		for(int i =1; i<=4;i++) {
//			for(int j = 1; j<=4; j++) {
//				System.out.print(i);
//			}
//			System.out.println();
//		}

		// 4321
		// 4321
		// 4321
		// 4321

		for (int i = 1; i >= 4; i++) {
			for (int j = 4; j >= 1; j--) {
				System.out.print(j);
			}
			System.out.println();
		}
	}

}
