package com.variable;

/*
 * 삼항 조건 연산자 (삼항 연산자)
 * 조건항이 먼저 온다. 
 * 조건항 ... ? 항1(true) : 항2(false) ... 참이면(?) 항1, 거짓이면(:) 항2
 */

public class OperEx05 {

	public static void main(String[] args) {
		int a = 20, b = 38, max;       //max는 변수명 (a,b 같은..)
		max = a > b ? ++a : ++b;
		
		System.out.println("max :"+max);
		System.out.println("a :"+a);
		System.out.println("b :"+b);
		
	}

}
