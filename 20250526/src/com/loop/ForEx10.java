package com.loop;

/*
 *  문]
 *       임의의 정수 두 개를 입력받아 두 수 사이의 합계를 구하는 프로그램을 구현하시오.
 *       
 *       첫 번째 정수 : 10
 *       두 번쨰 정수 : 1
 *       
 *       두 수의 합계 : 55
 *       
 */
import java.util.*;
public class ForEx10 {

	public static void main(String[] args) {

		/*
		for ( 초기값 ; 조건식 ; 증감식 ) {
			반복 수행할 문장
		}*/
		
		Scanner sc = new Scanner(System.in);
		int a, b, sum=0;
		System.out.print("첫 번째 정수 : ");
		a = sc.nextInt();
		System.out.print("두 번째 정수 : ");
		b = sc.nextInt();
		
		
		int t;
		if(a>b) {  //a자리에 작은 정수를 넣어줌
			t=a;
			a=b;
			b=t;
		}
		/* 위와 같음
		 * if (a >b) {
		 *    a = a ^ b;
		 *    b = b ^ a;
		 *    a = a ^ b;
		 */
		
		
		for(int i = a; i <=b ; i++) {
			sum += i;
		}
		System.out.println(sum);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
