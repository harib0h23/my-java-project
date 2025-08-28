package com.polymorphism;

public class Dog extends Animal{

	private String name;
	
	public Dog() {
		name = getClass().getSimpleName();
	}
	
	@Override
	public String scream() {
		// TODO Auto-generated method stub
		return "멍멍";
	}
	
	public String getName() {
		return name;
	}
	
	
}
