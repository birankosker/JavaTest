package com.neotech.lessonreview08_abstraction;

public class Albanian extends Human {
	
	public Albanian(String name) {
		super(name);
	}

	@Override
	public void talk() {
		System.out.println(name + "says pershendetje");
	}
	
	public void albanianDance() {
		System.out.println("dancing valle kosovare");
	}

}
