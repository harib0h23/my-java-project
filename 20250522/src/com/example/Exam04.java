package com.example;

/*
 *  문]
 *      정수 3개를 입력받고 3개의 정수 중 중간 크기의 수를 출력하는 프로그램을 구현하시오.
 *      if문 사용
 *      
 *      < 출력 결과 >
 *      정수 3개 입력 : 20 1900 33
 *      중간 값 : 33
 *      
 */

import java.util.*;
public class Exam04 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("정수 3개 입력 : ");
		int a, b, c;
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();		
		
		int t = a; // 초기화
		
		if((a >= b && a <= c) || (a >= c && a <= b))
			t = a;
		else if((b >= a && b <= c) || (b >= c && b <= a))
			t = b;
		else
			t = c;
		
		System.out.println("중간 값 : "+t);

		
		/*
		int a, b, c, t;
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		
		
		if(a < b) {
			t = a;
			a = b;
			b = t;
		}
		if(a < c) {
			t = a;
			a = c;
			c = t;
		}		
		if(b < c) {
			t = b;
			b = c;
			c = t;
		}
		
		System.out.println(b);		
		
		*/
	}

}
