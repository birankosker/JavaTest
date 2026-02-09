package com.neotech.lesson18;

public class LocalVariables {

	public static void main(String[] args) {

		boolean flag = true;
		
		if(flag == true) {
			System.out.println("yes");
			System.out.println(flag);
			
			boolean flag2 = false;
		}
		
		System.out.println(flag);
		//System.out.println(flag2); this doesnt exist
		
		for(int i=0; i<5; i++) {
			System.out.println(i);
		}
		//System.out.println(i); doesnt exist
		
	}

}
