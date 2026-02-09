package com.neotech.lesson18;

public class InstanceVariableDemo {

	public static void main(String[] args) {

		InstanceVariables iv = new InstanceVariables();
		System.out.println(iv.name);
		
		InstanceVariables iv2 = new InstanceVariables();
		System.out.println(iv2.name);
		
		iv2.name = "Alisan";
		System.out.println(iv.name);
		System.out.println(iv2.name);

	}

}
