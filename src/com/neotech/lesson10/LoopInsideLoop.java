package com.neotech.lesson10;

public class LoopInsideLoop {

//print the whole combination of house in a digital clock
// 00:00

	public static void main(String[] args) {

		// parent loop: hour
		// child loop: minutes

		for (int hour = 0; hour <= 23; hour++) {

			for (int min = 0; min <= 59; min++) {
				if (hour < 10) {
					System.out.print("0" + hour + ":");
				} else {
					System.out.print(hour + ":");
				}

				if (min < 10) {
					System.out.println("0" + min);
				} else {
					System.out.print(min);
				}
			}

		}

	}

}
