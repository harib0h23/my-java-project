package com.polymorphism;

public class Tiger extends Animal{
	
	private String name;
	public Tiger() {
		name = getClass().getSimpleName();
	}

	@Override
	public String scream() {
		// TODO Auto-generated method stub
		return "어흥";
	}
	
	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return name;
	}
	
}
