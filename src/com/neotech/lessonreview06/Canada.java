package com.neotech.lessonreview06;

public class Canada {

	public static void main(String[] args) {

		USA us = new USA();
		
		System.out.println("accessinf the variables from inside Canada");
		
		System.out.println("public ->" + us.bestSchool);
		System.out.println("default ->" + us.state);
		System.out.println("protected ->" + us.mainState);
		//System.out.println("private ->" + us.capitalCity); error it has to be in same class
	
	us.attendNeotech();
	us.playNBA();
	//us.selectPresident(); bc its private
	}

}
