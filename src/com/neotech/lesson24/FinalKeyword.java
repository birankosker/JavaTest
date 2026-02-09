package com.neotech.lesson24;

public class FinalKeyword {

	public static String str = "Hello";
	public static final String str2 = "Bye";
	
	
	
	public static void main(String[] args) {

		str = "Hi"; //reassign is possible
		System.out.println(str);
		
		//str2 = "Chio";//can not be reassing bc the final keyword
		
		final String str3 = "Java is fun";
		//can not reassign its value
		
		
	}
	
	//can not be overriding for the final method
	public final void hello() {
		System.out.println("hello");
	}
	
	//can be overload
	public final void hello(String str) {
		System.out.println("hello " + str);
	}

}

class ChildFinalKeyword extends FinalKeyword{
	//final methods can not be overriden
	//public void hello() { //
		//System.out.println("hello");
	//}


public final void hello(int i) {
	//overloading a final method is allowed
	System.out.println("hello " + i);
}
}