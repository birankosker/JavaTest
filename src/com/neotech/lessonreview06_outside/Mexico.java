package com.neotech.lessonreview06_outside;

import com.neotech.lessonreview06.USA;

public class Mexico {

	public static void main(String[] args) {
		USA us = new USA();
		
		System.out.println("public ->" + us.bestSchool);
		//System.out.println("default ->" + us.state); should be under the same package
		//System.out.println("protected ->" + us.mainState); should be under the same package
		//System.out.println("private ->" + us.capitalCity);
	
	us.attendNeotech();
	//us.playNBA(); error bc its not under same package
	}
}
