package com.condition;

import java.util.Scanner;

/*
 *  문]
 *      사용자로부터 세 개의 정수를 입력받아
 *      작은수부터 큰수를 순서대로 출력하는 프로그램을 구현하시오.
 *      
 *     - 실행결과 -
 *       첫번째 : 16
 *       두번째 : 8
 *       세번째 : 21
 *       
 *     출력결과 --> 8 16 21
 */ 

public class IfEx09 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int a, b, c, imsi; // 임시 공간 필요
		
		System.out.print("첫번째 정수 : ");
		a = sc.nextInt();
		System.out.print("두번째 정수 : ");
		b = sc.nextInt();
		System.out.print("세번째 정수 : ");
		c = sc.nextInt();
		
		if (a > b) {
		//	imsi = a;   --- 스왑
		//	a = b;
		//	b = imsi;
			
			a = a ^ b;  //xo연산자 사용
			b = b ^ a;
			a = a ^ b;
		}
		
		if (a > c) {
			// imsi = a;
			// a = c;
			// c = imsi;			

			a = a ^ c;
			c = c ^ a;
			a = a ^ c;
		}
		
		if (b > c) {
			// imsi = b;
			// b = c;
			// c = imsi;
	
			b = b ^ c;
			c = c ^ b;
			b = b ^ c;
		}
		
		
		System.out.printf("결과 --> "+"%d %d %d", a, b, c);	// == System.out.println("결과 -->"+a+" "+b+" "+c);
		
	}

}
