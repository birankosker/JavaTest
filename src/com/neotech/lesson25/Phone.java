package com.neotech.lesson25;

public abstract class Phone {
	
	public void call() {
		System.out.println("phones can make calls");
	}
	
	public void text() {
		System.out.println("phones can send texts");
	}
	
	//unimplemented methods (abstract methods)
	public abstract void takePicture();
	
	public abstract void playMusic();

}

class iPhone extends Phone{
//since this is not an abstract class, and I am extending an abstract class,
//then I have to implement the unimplemented methods of the parent class
	@Override
	public void takePicture() {
		System.out.println("iphones takes good photos");
		
	}

	@Override
	public void playMusic() {
		System.out.println("iphones can play music");
		
	}
	
	public void call() {
		System.out.println("iphones can also make call");
	}
	
}

class Samsung extends Phone{

	@Override
	public void takePicture() {
		System.out.println("samsung takes best photos");
		
	}

	@Override
	public void playMusic() {
		System.out.println("samsung can play music too");
		
	}
	
	public void GooglePlay() {
		System.out.println("samsung has google play");
	}
	
}
