package com.example;

/*
 *  문]
 *      원화를 입력받아 달러로 바꾸는 프로그램을 구현하시오.
 *      1$ = 1400원
 *       < 출력 결과 > 
 *      원화입력 : 2800
 *      2800원은 $2.0입니다.
 */
import java.util.*;
public class Exam01 {

	public static void main(String[] args) {

		 Scanner sc = new Scanner(System.in);
		int won; //원화를 입력받을 변수
		
		final double rate = 1400.0;   //1$=1400
		double dollar = 0;
		
		System.out.print("원화입력 : ");		
		won = sc.nextInt();
		
		dollar = won / rate;
		
		System.out.println(won+"은 $"+dollar+"입니다.");	
		
		
		/*		
		Scanner sc = new Scanner(System.in);
		System.out.print("원화 입력 : ");
		
		int w = sc.nextInt();
		float d = w/1400.0f;
		
		System.out.print(w+"는"+'$'+d+"입니다.");
		*/
		
	}

}
