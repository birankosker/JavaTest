package com.neotech.lesson34;

public class InfoAboutException {

	public static void main(String[] args) {

		String str = "Hello";
		
		try {
			
		
		char c =str.charAt(10);
		System.out.println(c);
		
		} catch (StringIndexOutOfBoundsException e) {
			e.printStackTrace();
			System.out.println(e);
			System.out.println(e.getMessage());
			System.out.println("please stay in index range");
			
		
		
		}
	}

}
