package com.Exam9;

public class Div {
	
	int a;
	int b;
	
	
	void setValue(int a, int b) { // 피연산자 값을 객체 내에 저장한다.
		this.a = a;
		this.b = b;
	}
	
	int calculate() { // 클래스의 목적에 맞는 연산을 실행하고 결과를 리턴한다.
		int re = 0;
		if (b == 0) {
			System.out.println("0으로 나눌 수 없습니다");
			//System.exit(0);
		} else {
			re = a / b;
			return re;
		} return -1;// 아무것도 없음, 부정의 의미 1도 0도 아님
	}
}
