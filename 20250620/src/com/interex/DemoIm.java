package com.interex;

public class DemoIm implements Demo {

	@Override  //이 키워드가 없으면 일반메소드
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("인터페이스 메소드 재정의");
	}
	
	public void write() {
		System.out.println("클래스에 정의된 메소드");
	}

}
