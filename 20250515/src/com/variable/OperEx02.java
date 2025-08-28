package com.variable;

/* 산수 연산자 : +, -, *, /, %
 *  		byte, short, char, int 사이의 연산 결과는 int형으로 결정됨
 * 			long, float, double 일 때의 연산결과는 큰자료형으로 결정됨
 * 
 * 
 */

public class OperEx02 {

	public static void main(String[] args) {
				
		short a, b;
		a = b = 10;  //a=10; b=10; 과 같음
		
		int c = a + b; // short으로 하면 더했을 때 큰 자료형을 요구하므로 에러, int형으로 선언되어야 함
		System.out.println("c의 값은 :"+c);
	}

}
