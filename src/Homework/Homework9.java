package Homework;

import java.util.Scanner;

public class Homework9 {
//Write a program that asks the user to enter
//his/her username and password until the user enters 
//them correctly.
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
        String username = "neo";
        String password = "tech";
        
        do {
        	System.out.println("Enter your username: ");
        	username = input.next();
        	System.out.println("Enter your password: ");
        	password = input.next();
        	
            if(username.equals("neo") && password.equals("tech")) {
            	 System.out.println("congrats");
                 break;
            }
            
        } while(true);
		
        
	}

}
