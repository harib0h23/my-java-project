package com.loop;

/*
 * 	문]
 *     1~100까지의 수 중 전체합계, 홀수의 합, 짝수의 합을 구하는 프로그램을 구현하시오.
 */

public class ForEx02 {

	public static void main(String[] args) {

		/*  1~10까지의 합계를 구하는 프로그램
		int i, sum = 0;
		for(i = 1 ; i <=10 ; i++) {
			sum+=i;
			System.out.println("1부터 "+i+"까지의 합계 : "+sum);
		}
		System.out.println("1부터 "+i+"까지의 합계 : "+sum);
		 */
		
		int i, sum = 0;
		int odd = 0, even = 0;   //odd 홀수, even 짝수
		
		for(i = 1 ; i <= 100 ; i++) {
			if(i % 2 == 0)
				even += i;
			else
				odd += i;
			
			sum +=i; //전체의 합계
		}
		System.out.println("1부터 "+i+"까지의 합계 : "+sum);
		System.out.println("1부터 "+i+"까지 중 홀수의 합계 : "+odd);
		System.out.println("1부터 "+i+"까지 중 짝수의 합계 : "+even);
		
	}

}
