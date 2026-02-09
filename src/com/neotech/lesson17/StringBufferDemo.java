package com.neotech.lesson17;

public class StringBufferDemo {

	public static void main(String[] args) {

		String str = "Hello";
		String str2 = new String("Hello"); //instantiating
		//they are same
		
		//lets create a mutable object
		StringBuffer sb = new StringBuffer("Hello");
		System.out.println(sb);
		
		//we use string buffer when we expect frequent changes
		
		
	}

}
