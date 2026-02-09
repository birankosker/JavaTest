package com.neotech.lesson34;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ExceptionIntro {

	public static void main(String[] args) throws Exception {

		int a = 10;
		int b = 0;
		
		//System.out.println(a/b); // arithmetic exception
	
	String filePath = "";
	//FileInputStream fis = new FileInputStream(filePath); //FileNotFoundException
	
	Exception ex = new Exception();
	//throw (ex); //execution stops right away
	
	System.out.println("Hi there");
	
	NullPointerException npe = new NullPointerException();
	//throw(npe);
	
	System.out.println("end of our code");
	
	//If an exception happens; it has to be handled
	
	
	}
	

}
