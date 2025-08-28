package com.Exam9;

public class Sub {
	
	int a;
	int b;
	
	
	void setValue(int a, int b) { // 피연산자 값을 객체 내에 저장한다.
		this.a = a;
		this.b = b;
	}
	
	int calculate() {  // 클래스의 목적에 맞는 연산을 실행하고 결과를 리턴한다.
	
		int re = a - b;
		return re;
		
	}

}
