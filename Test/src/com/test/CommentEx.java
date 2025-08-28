package com.test;

//현재 행을 주석처리하고자 할 때 사용함(한 줄) - 단행주석
/* 여러 줄을 주석문으로 처리하고자 할 때 사용함 - 다행주석 */
/** 문서화 주석처리용(작성자, 날짜 등) */

public class CommentEx {

	public static void main(String[] args) {

		System.out.println("문자열 값 : "+10); //계산 안되는 '문자' +는 문자열과 숫자를 연결
		System.out.println(10);
		System.out.println("ab");
		System.out.println('a'); //두 글자는 처리가 안됨
	
		/*
		int c= 10; //'='은 대입의 의미, 먼저 있던 값에 들어감
		c=20;
		c=30; //최종값은 30이 됨
		c=12.00;
		*/
		
		//10 + 4 = 14
		int a=10, b=4, c=0; //변수의 선언과 초기화(바로 초기값을 넣음)
		
		c = a + b;
		System.out.println(c);
		
		System.out.println(); //한 행을 바꿈
		
		System.out.printf("%d + %d = %d",a,b,c);
		
		
	}

}