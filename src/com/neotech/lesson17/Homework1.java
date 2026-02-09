package com.neotech.lesson17;

public class Homework1 {
	//write a program to get a new String without any spaces
	
public static void main(String[] args) {
	
	String str1 = "I love Java";
	
	//replace method:
	String strWithNoSpace = str1.replace(" ", "");
	System.out.println(strWithNoSpace);
	
	//replaceAll() method:
	String str2 = "I love programming in Python and I wanna learn more Python";
	//lets replace pyhton with java
	String newString = str2.replaceAll("Python", "java");
	System.out.println(newString);
	
  }
}
