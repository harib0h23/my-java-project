package com.polyExam;

public class Tv extends Product{

	public Tv() {
		// 부모 클래스의 생성자를 호출함
		super(100);
	}
	
	@Override
	public String toString() {
		return "Tv";
	}
	
}
