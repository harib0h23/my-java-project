package com.condition;

import java.util.Scanner;

/*
 * 문]
 *      사용자로부터 임의의 년도를 입력받아 
 *      입력받은 년도가 윤년인지 평년인지를 판정하는 프로그램을 구현하시오.
 *      
 *      윤년의 판정 조건
 *       년도가 4의 배수이면서 100의 배수가 아니거나 
 *       400의 배수이면 윤년이다
 *       그렇지 않으면 평년이다
 *      
 */

public class IfEx04 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n;
		String str;
		System.out.print("년도 입력 :");
		n =sc.nextInt();
		
		
		/* (1) if문
		if ((n % 4 == 0 && n % 100 != 0) || (n % 400 == 0)){
			System.out.println("윤년");
		}else 		
			System.out.println("평년");
		*/
		
		// (2) 삼항연산자
		 str = ((n % 4 == 0 && n % 100 != 0) || (n % 400 == 0)) ? "윤년" : "평년";
			System.out.println(str);

		
	}

}
