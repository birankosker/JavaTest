package com.neotech.lessonreview05;

public class Methods {

	void printWelcomeFivetimes() {
		for(int i = 1; i<=5; i++) {
			System.out.print("Welcome ");
		}
		System.out.println();
	}
	void printWelcomeFiveTimes(int n) {
		for(int i = 1; i<=n; i++) {
			System.out.print("Welcome");
		}
		System.out.println();
	
	}
	
	public static void main(String[] args) {
		
		Methods m = new Methods();
		m.printWelcomeFivetimes();
		
		m.printWelcomeFiveTimes(1);
	}
	
}
