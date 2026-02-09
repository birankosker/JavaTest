package com.neotech.lesson05;

public class ElseIfCondition {

	public static void main(String[] args) {

		double d1 = 45.7;
		double d2 = 34;
		
		// how many possible conditions we have?
		// 3: >,<,=
		
		
	//	if (expression1){
			

	//	} else if (expression2) {
			
	//	} else if (expression3) {

	// } else {
	// }
		
		if(d1 > d2) {
			System.out.println(d1 + "is greater than " + d2);
			
		}
		else if (d1 < d2) {
			System.out.println(d1 + "is less than " + d2);
		}
		else {
			System.out.println(d1 + "is equal to " + d2);
		}
	}


}
