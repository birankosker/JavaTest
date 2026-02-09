package com.neotech.lesson32;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class PropertiesFileReading {

	public static void main(String[] args) throws IOException {

		//to read from a file:
		//1- locate the file
		String filePath = "C:\\Users\\biran\\eclipse-workspace\\JavaBasics\\configs\\example.properties";
		 
		//2- read the file using FileInputStream
		FileInputStream fis = new FileInputStream(filePath);
		
		//3-this step depends on the type of file we are reading
		//in our case it is a properties file
		
		Properties prop = new Properties();
		
		//load the data
		prop.load(fis); 
		
		String name = prop.getProperty("name");
		System.out.println("Name ---> " + name);
		
		Set<Object> keys = prop.keySet();
		System.out.println(keys);
		
		Collection<Object> values = prop.values();
		System.out.println(values);
		

	
	}

}
