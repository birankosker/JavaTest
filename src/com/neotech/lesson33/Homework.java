package com.neotech.lesson33;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

public class Homework {

	public static void main(String[] args) throws IOException {

		//String filePath = "C:\\Users\\biran\\eclipse-workspace\\JavaBasics\\configs\\homework.txt";
		//using the full path is not a good practice
		//because this wont work for other people sharing the projecy
		
		//instead use a dynamic location of the file
		//1- get the current project directory

		String projectPath = System.getProperty("user.dir");
		System.out.println(projectPath);
		
		//2- add the file location to it
		String filePath = projectPath + "/configs/homework.txt";
		
		//create a fileinputsteam object to read the file
		FileInputStream fis = new FileInputStream(filePath);
		
		//create a properties object
		Properties prop = new Properties();
		
		//load the properties object
		prop.load(fis);
		
		System.out.println(prop);
		
		String browser = prop.getProperty("browser");
		System.out.println(browser);
		
		Set<Object> keys = prop.keySet();
		System.out.println(keys);
		
		for(Object key : keys) {
			System.out.println(key + " -->" + prop.get(key));
		
		//Selenium steps
			System.out.println("I am openin the " + prop.getProperty("browser") + "browser");
			System.out.println("I go to this url" + prop.getProperty("url"));
		    System.out.println("I enter the username: " + prop.getProperty("username"));
		    System.out.println("I enter the password: " + prop.getProperty("password"));
		
		    //Lets add a new property
		    prop.setProperty("phone_number", "555 333 5555");
		    
		    // i need a fileoutputstem object to write
		    FileOutputStream fos = new FileOutputStream(filePath);
		    
		    //write to the file
		    prop.store(fos, "Added the phone_number key");
		}
	}

}
