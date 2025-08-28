package com.example;

/*
 *  문]
 *      두 자리의 정수(10~99 사이)를 입력받고,
 *      10의 자리와 1의 자리가 같은지를 판별하는 프로그램을 구현하시오.
 *      
 *      < 출력 결과 >
 *      두 자리 정수 입력 (10~99) : 77
 *      10의 자리와 1의 자리가 같습니다.      
 *      
 *      두 자리 정수 입력 (10~99) : 67
 *      10의 자리와 1의 자리가 다릅니다.      
 */
import java.util.*;

public class Exam02 {

	public static void main(String[] args) {
	
		//첫번째 답
		Scanner sc = new Scanner(System.in);
		System.out.print("두 자리 수의 정수(10~99)입력 : ");
		int a = sc.nextInt();		
		int i, j;
		
		if(a < 10 || a > 99) {
			System.out.println("범위를 벗어났습니다.");
			return;
		}
		
		i = a / 10;
		j = a % 10;

		if (i == j) {
			System.out.println("10의 자리와 1의 자리가 같습니다.");
		} else
			System.out.println("10의 자리와 1의 자리가 다릅니다.");
		
		
		
		/* 두번째 답
		Scanner sc = new Scanner(System.in);
		System.out.print("두 자리 수의 정수(10~99)입력 : ");
		int a = sc.nextInt();		
		int i = a/10;
		int j = a%10;

		if (a >= 10 && a <= 99) {
			if (i == j) {
				System.out.println("10의 자리와 1의 자리가 같습니다.");
			} else
				System.out.println("10의 자리와 1의 자리가 다릅니다.");
		} else
			System.out.print("범위를 벗어난 숫자입니다.");
	/*
		
		
	/*	세번째 답
		if (a >=10 && a <= 99) {
			if(a%11==0) {
				System.out.println("10의 자리와 1의 자리가 같습니다.");
			}else
				System.out.println("10의 자리와 1의 자리가 다릅니다.");
		}else 
			System.out.print("범위를 벗어난 숫자입니다.");
	*/
		
		
		
	}
}
