package com.neotech.lesson20;

public class ThisKeywordDemo {

	public static void main(String[] args) {

		ThisKeyword obj1 = new ThisKeyword();
		obj1.sum(10, 45);
		
		System.out.println("---------");
		
		ThisKeyword obj2 = new ThisKeyword(3,9);
		obj2.sum(10,20);
	}

}
